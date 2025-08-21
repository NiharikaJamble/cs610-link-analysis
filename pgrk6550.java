//NIHAIKA JAMBLE 6550
import static java.lang.Math.*;
import java.io.*;
import java.util.*;

public class pgrk6550 {

	public static void main(String[] args) {
		System.out.println( "Execution started: "+ new Date().toString());
		long start_time = System.currentTimeMillis();


		//Initialization of all the variables
		int nodeCount = 0;
		int edgeCount = 0;
		int maxNodeCount = 10;
		int iterationCount = 0;
		double errorRate = 0.0;
		double initialValue = 0.0;
		final double d = 0.85;  // damping factor used to calculate page rank value
		boolean casecheckflag=false;// this flag will be true only when nodeCound> maxnodeCound

		int[] outDegreeArray= null;  // Number of outgoing links from a node
		double[] pageRankArray=null; // Page rank value array 
		double[] prevRankArray = null; // Page rank value of previous iteration (t-1)		
		int[][] adjMatrix = null; //adjacency matrix representation of graph


		//Checking if the provided arguments are in correct format before proceeding
		if(args.length != 3) {
			System.out.println("Argument format: pgrk6550 iterations(int) initialvalue(int) filename(name of file)");
			System.exit(1);
		}
		
		//-----------------------------------------------------------------------------------------		
		
		// START: Reading run time arguments
		iterationCount = Integer.parseInt(args[0]);
		int initial_value = Integer.parseInt(args[1]);
		// Checking correctness of initial value as per defined criteria
		if(initial_value >=2  || initial_value <= -3)  {
			System.out.println("Enter initialvalue in the range of -2 to 1.");
			System.exit(1);
		}
		String filename = args[2];
		// END: Reading run time arguments  

		
		//-----------------------------------------------------------------------------------------		
		
		// START: Reading input file provided
		try {      
			
			Scanner sc = new Scanner(new File(filename));              

			nodeCount = sc.nextInt();
			edgeCount = sc.nextInt();

			//Adjacency matrix representation of graph
			adjMatrix = new int[nodeCount][nodeCount];

			//initializing values of all nodes to zero
			for(int i = 0; i < nodeCount; i++) {
				for(int j = 0; j < nodeCount; j++) {
					adjMatrix[i][j] = 0;
				}
			} 

			//building each edge in the matrix by adding 1 to each edge
			for(int i=0; i<edgeCount; ++i) {
				adjMatrix[sc.nextInt()][sc.nextInt()] = 1; 

			}
			sc.close();
			
		}
		catch(FileNotFoundException e) {
			System.out.println("File not found");
			System.exit(1);
		}	
		// END: Reading input file provided

		
//==========================================================================================================================
		// START: PAGE RANK ALGORITHM
		
		//START: Set initialValue according to nodeCount and calculate errorRate if needed
		if(nodeCount > maxNodeCount)//if nodeCount is more than 10(maxNodeCount) then according to conditions arg[1](initialValue) will be  -1
		{
			initialValue = setInitialValue6550(-1,nodeCount); 
			iterationCount = 0;
			errorRate = setErrorRate6550(iterationCount);
			casecheckflag=true;
		}
		else if(nodeCount > 0 && nodeCount <=maxNodeCount) //if nodeCount is positive and less than 10(maxNodeCount) then arg[1](initialValue) will be calculated according to condition 
		{
			initialValue = setInitialValue6550(Integer.parseInt(args[1]),nodeCount);
			if(Integer.parseInt(args[0]) <=0) // if iterationCount provided in input is 0, then we need to calculate errorRate according to conditions provided
			{

				errorRate = setErrorRate6550(Integer.parseInt(args[0]));
			}
			else {
				iterationCount = Integer.parseInt(args[0]);
			}
		}
		else {
			System.out.println("Number of nodes cannot be negative.");
			System.exit(1);
		}	
		//END: Set initialValue according to nodeCount and calculate errorRate if needed
		
		
		//---------------------------------------------------------------------------------------------------------------------

		///////////////// START ////////////////////

		//START: Populate outDegreeArray
		outDegreeArray = new int[nodeCount];
		for (int i=0; i < nodeCount; i++) {
			outDegreeArray[i] = 0;
			for (int j = 0; j < nodeCount; j++) {
				outDegreeArray[i] += adjMatrix[i][j];
			}
		}
		//END: Populate outDegreeArray
		
		//---------------------------------------------------------------------------------------------------------------------

		//START: Populate prevRankArray with initialValue calculated above

		prevRankArray = new double[nodeCount];
		for(int i=0; i<nodeCount; i++) {
			pageRankArray = new double[nodeCount];
			prevRankArray[i] = initialValue;
		}   
		//END: Populate prevRankArray with initialValue calculated above
		
		//---------------------------------------------------------------------------------------------------------------------

		
		//START CASE 1: iteration count is a valid positive value
		if(iterationCount>0) 
		{ 

			//Print the Base case with the initial values of page ranks
			System.out.print("Base    : 0");
			for(int node = 0; node < nodeCount; node++) {
				System.out.printf(" :P[" + node + "]=%.7f",prevRankArray[node]);
			}

			//Start calculating page rank of each node based on PageRank formula
			for (int itr=1; itr <= iterationCount; itr++) { //Start of iteration

				//Initialize the pageRankArray with 0
				for (int i = 0; i < nodeCount; i++) {
					pageRankArray[i] = 0.0;
				}

				//---------------------------------------------------------------------------------------------------------------------------------------------------
				
				//START: Updating pageRankArray for current_node by calculating contribution of each node ( ie from_node) , here direction of graph is (from_node --> to_current_node)
				for (int to_current_node = 0; to_current_node < nodeCount; to_current_node++) {
					for (int from_node = 0; from_node < nodeCount; from_node++) {
						if(adjMatrix[from_node][to_current_node] == 1) {
							pageRankArray[to_current_node] += prevRankArray[from_node]/outDegreeArray[from_node];
						}
					}
				}
				//END: Updating pageRankArray for current_node by calculating contribution of each node ( ie from_node) , here direction of graph is (from_node --> to_current_node)

				
				//----------------------------------------------------------------------------------------------------------------------------------
				
				//START: ACTUAL FORMULA
				System.out.println();
				System.out.print("iterationCount    : " + itr);
				for (int node=0; node < nodeCount; node++) {
					pageRankArray[node] = (1-d)/nodeCount + d*pageRankArray[node];
					System.out.printf(" :P[" + node + "]=%.7f",pageRankArray[node]);
				}
				//END: ACTUAL FORMULA
				
				//----------------------------------------------------------------------------------------------------------------------------------

				//Updating prevRankArray for next iteration
				for (int j = 0; j < nodeCount; j++) {
					prevRankArray[j] = pageRankArray[j];
				}

			} //End of iterations

		}//END CASE 1: iteration count is a valid positive value

		else { //START CASE 2: iteration count is not a valid positive value

				//START CASE 2.2: nodeCount > maxNodeCount(10) also iteration = 0
				//In this case we iterate till difference between two consecutive iterations is less than or equal to calculated errorRate
				if(!casecheckflag){
					//Base case:
					System.out.print("Base    : 0");
					for(int node = 0; node < nodeCount; node++) {
						System.out.printf(" :P[" + node + "]=%.7f",prevRankArray[node]);
					}
				}
				int iterationCountTracker=0;
				do {

					if (iterationCountTracker > 0) { 
						//Update prevRankArray for next iteration
						for (int k = 0; k < nodeCount; k++) {
							prevRankArray[k] = pageRankArray[k];
						}						
					
					}
					

					//Initialize the pageRankArray with 0
					for (int i = 0; i < nodeCount; i++) {
						pageRankArray[i] = 0.0;
					}

					//---------------------------------------------------------------------------------------------------------------------------------------------------
					
					//START: Updating pageRankArray for current_node by calculating contribution of each node ( ie from_node) , here direction of graph is (from_node --> to_current_node)
					for (int to_current_node = 0; to_current_node < nodeCount; to_current_node++) {
						for (int from_node = 0; from_node < nodeCount; from_node++) {
							if(adjMatrix[from_node][to_current_node] == 1) {
								pageRankArray[to_current_node] += prevRankArray[from_node]/outDegreeArray[from_node];
							}
						}
					}
					//END: Updating pageRankArray for current_node by calculating contribution of each node ( ie from_node) , here direction of graph is (from_node --> to_current_node)
					
					//----------------------------------------------------------------------------------------------------------------------------------

					iterationCountTracker++;
					//----------------------------------------------------------------------------------------------------------------------------------
					
					//START: ACTUAL FORMULA
					if(!casecheckflag)
					{
						System.out.println();
						System.out.print("iterationCount    : " + iterationCountTracker);
					}

					for (int node=0; node < nodeCount; node++) {
						pageRankArray[node] = (1-d)/nodeCount + d*pageRankArray[node];
						if(!casecheckflag){
							System.out.printf(" :P[" + node + "]=%.7f",pageRankArray[node]);
						}
					}
					//END: ACTUAL FORMULA
					
					//----------------------------------------------------------------------------------------------------------------------------------

				} while (checkDiffLessThanorEqualToErrorRate6550(pageRankArray,prevRankArray,errorRate,nodeCount) == false);
				if(casecheckflag){
					//Print the pageRank values for each vertex for last iteration
					System.out.println();
					System.out.print("iterationCount    : " + iterationCountTracker);

					for (int node=0; node < nodeCount; node++) {
						System.out.println();
						System.out.printf("P["   + node + "]=%.7f",pageRankArray[node]);
					}
				}

			 

		} //END CASE 2: iteration count is not a valid positive value
		System.out.println();	
		long end_time = System.currentTimeMillis();
		long difference = end_time-start_time;
		System.out.println( "Execution ended: "+new Date().toString()+ " | time needed in milliseconds :"+difference);	

	} 

	// This method sets value of initialValue variable according to conditions mentioned in question
	public static double setInitialValue6550 ( int initialValue, int numVertices)	{

		double initialvalue = 0;
		// if input is 0, then the initial value is 0
		if(initialValue == 0 ) {
			initialvalue = 0.0;
		}
		// if input is 1, then the initial value is 1
		else if(initialValue == 1) {
			initialvalue = 1.0;
		}
		// if input is -1, then the initial value is 1 / n
		else if(initialValue == -1) {

			initialvalue = 1.0/numVertices;
		}
		// if input is -2, then the initial value is 1 / square root(n)
		else if(initialValue == -2) {
			initialvalue = 1.0/Math.sqrt( numVertices );
		}		

		return initialvalue;
	}

	//This method will calculate errorRate for each iteration
	public static double setErrorRate6550 ( int iterationCount) {
		if (iterationCount == 0)//for iterations = 0, return error rate of 10^-5
		{
			return (1.0/Math.pow(10.0,5.0));
		}
		else //for iterations = n, n<0, return error rate of 10^-n
		{
			return (1.0/Math.pow(10.0, -iterationCount));
		}
	}

	//This method returns true if the difference of last two iterations is less than or equal to error rate
	public static boolean checkDiffLessThanorEqualToErrorRate6550(double[] curr, double[] prev, double errorRate, int nodeCount)
	{
		for(int i = 0 ; i < nodeCount; i++) {
		 	//System.out.printf("P["+i+"]==> Curr=%.7f | prev=%.7f | diff=%.7f | errorRate=%.7f",curr[i],prev[i],abs(prev[i] - curr[i]),errorRate);
		 	//System.out.println();
			if ( abs(prev[i] - curr[i]) > errorRate ) 
				return false;
		}
		return true;
	} 
}