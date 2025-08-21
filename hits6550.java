//NIHARIKA JAMBLE 6550
import java.util.*;
import java.io.*;
import static java.lang.Math.*;

public class hits6550 {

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
		int[][] adjMatrix = null; //adjacency matrix representation of graph
		boolean casecheckflag=false;
		
		double[] hubArray=null;	// value of auth (of current iteration (t))
		double[] authArray=null;   // value of Authority (of current iteration (t))

		double[] prevHubArray = null;	//previous value of auth (of previous iteration (t-1))
		double[] prevAuthArray = null;	//previous value of Authority (of previous iteration (t-1))
		
        
		//Checking if the provided arguments are in correct format before proceeding
		if(args.length != 3) {
	            System.out.println("Argument format: hits6550 iterations(int) initialvalue(int) filename(name of the file)");
	            System.exit(1);
	    }
		//-----------------------------------------------------------------------------------------		
		// START: Reading run time arguments

	    iterationCount = Integer.parseInt(args[0]);
	    int initial_value = Integer.parseInt(args[1]);
	    if(initial_value < -2 || initial_value > 1)  {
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
	  	// START: KLEINBERG'S HITS ALGORITHM
		//START: Set initialValue according to nodeCount and calculate errorRate if needed
		if(nodeCount > maxNodeCount) //if nodeCount is more than 10(maxNodeCount) then according to conditions arg[1](initialValue) will be  -1
		{
		   	initialValue = setInitialValue6550(-1,nodeCount); 
		    iterationCount = 0;
		    errorRate = setErrorRate6550(iterationCount);
		}
		else if(nodeCount > 0 && nodeCount <=maxNodeCount) {
		  	initialValue = setInitialValue6550(Integer.parseInt(args[1]),nodeCount);//if nodeCount is positive and less than 10(maxNodeCount) then arg[1](initialValue) will be calculated according to condition
		  	if(Integer.parseInt(args[0]) <=0) {
		  		
		  		errorRate = setErrorRate6550(Integer.parseInt(args[0]));
		  	}
		  	else {
		  		iterationCount = Integer.parseInt(args[0]);
		  	}
		}
		else {
		   	System.out.println("Number of vertex cannot be negative.");
		   	System.exit(1);
		}	
		
		//START: Populate HUB and AUTHORITY arrays for each node with calculated initial value
		hubArray = new double[nodeCount];
		authArray = new double[nodeCount];
		for(int i=0; i<nodeCount; i++) {
			hubArray[i] = initialValue;
			authArray[i] = initialValue;
		}        
		//END: Populate HUB and AUTHORITY arrays for each node with calculated initial value
		
		//---------------------------------------------------------------------------------------------------------------------

		
		if(iterationCount>0) //START CASE 1: iteration count is a valid positive value
		{ 			
			    //Print the Base case with the initial values of page ranks
		        System.out.print("Base:    0 :");
		        for(int i = 0; i < nodeCount; i++) {
		          System.out.printf(" A/H[%d]=%.7f/%.7f",i,authArray[i],hubArray[i]); 
		        }
		        
			
			for(int itr = 1; itr <= iterationCount; itr++) {
				//Initialize the authorityArray with 0
				for(int a = 0; a < nodeCount; a++) {
                    authArray[a] = 0.0;
                }
            
			//---------------------------------------------------------------------------------------------------
				
			// START: Updating authority array, by using values from hub array	
                for(int authnode = 0; authnode < nodeCount; authnode++)//All auth nodes 
                {	
                    for(int incomingnode = 0; incomingnode < nodeCount; incomingnode++)//loop iterates all possible nodes that can have an incoming edge to auth nodes 
                    { 
                        if(adjMatrix[incomingnode][authnode] == 1) // check if edge exists from incoming node to auth node
                        	{ 
                            authArray[authnode] += hubArray[incomingnode]; 
                        }
                    }
                }
             // END: Updating authority array, by using values from hub array
            
	        //------------------------------------------------------------------------------------------------------

				
                //Initialize the hubArray with 0
				for(int h = 0; h < nodeCount; h++) {
                    hubArray[h] = 0.0;
                }
                
	             // START: Updating hub array using newly calculated authority array 

				for(int hubnode = 0; hubnode < nodeCount; hubnode++) //all hub nodes
				{ 
					for(int outgoingnode = 0; outgoingnode < nodeCount; outgoingnode++) //loop iterates all possible nodes that can have an outgoing edge from hub nodes
					{ 
						if(adjMatrix[hubnode][outgoingnode] == 1)// if there is link from hubnode to outgoingnode
						{ 
							hubArray[hubnode] += authArray[outgoingnode]; 
						}
					}
				}
	             // END: Updating hub array using newly calculated authority array 
                
    	        //------------------------------------------------------------------------------------------------------

                
                //START: Scaling values of Authority and Hub array
                ScaleValues6550(authArray, nodeCount);
                ScaleValues6550(hubArray, nodeCount);
                //END: Scaling values of Authority and Hub array
                
                //Print current iteration
                System.out.println();
                System.out.print("iterationCount:    " + (itr) + ":");
                for(int i = 0; i < nodeCount; i++) {
                    System.out.printf(" A/H[%d]=%.7f/%.7f",i,authArray[i],hubArray[i]); 
                }
   
            }
			
		}//END CASE 1: iteration count is a valid positive value
		
		 //START CASE 2: Iteration count is not a valid positive value
		else{
		prevAuthArray = new double[nodeCount];
		prevHubArray = new double[nodeCount];
		
		if(!casecheckflag)
		{//Base case:
			System.out.print("Base:    0 :");
	        for(int i = 0; i < nodeCount; i++) {
	          System.out.printf(" A/H[%d]=%.7f/%.7f",i,authArray[i],hubArray[i]); 
	        }
		}
		int iterationCountTracker=0;
		
		do {
				// START: Populate previous iteration hub and authority arrays with current hub and authority array values.
				for (int i = 0; i < nodeCount; i++) {
					prevAuthArray[i] = authArray[i];
					prevHubArray[i] = hubArray[i];
				}
				// END: Populate previous iteration hub and authority arrays with current hub and authority array values.
				//---------------------------------------------------------------------------------------------------------
				
				
				
				//==============================================================================================================
				//START: KLEINBERG'S HITS ALGORITHM
				
				 //Initialize the authArray with 0
				for(int a = 0; a < nodeCount; a++) {
                    authArray[a] = 0.0;
                }
            
			//---------------------------------------------------------------------------------------------------
				
			// START: Updating authority array, by using values from hub array	
                for(int authnode = 0; authnode < nodeCount; authnode++)//All auth nodes 
                {	
                    for(int incomingnode = 0; incomingnode < nodeCount; incomingnode++)//loop iterates all possible nodes that can have an incoming edge to auth nodes 
                    { 
                        if(adjMatrix[incomingnode][authnode] == 1) // check if edge exists from incoming node to auth node
                        	{ 
                            authArray[authnode] += hubArray[incomingnode]; 
                        }
                    }
                }
             // END: Updating authority array, by using values from hub array
            
	        //------------------------------------------------------------------------------------------------------

				
                //Initialize the hubArray with 0
				for(int h = 0; h < nodeCount; h++) {
                    hubArray[h] = 0.0;
                }
                
	             // START: Updating hub array using newly calculated authority array 

				for(int hubnode = 0; hubnode < nodeCount; hubnode++) //all hub nodes
				{ 
					for(int outgoingnode = 0; outgoingnode < nodeCount; outgoingnode++) //loop iterates all possible nodes that can have an outgoing edge from hub nodes
					{ 
						if(adjMatrix[hubnode][outgoingnode] == 1)// if there is link from hubnode to outgoingnode
						{ 
							hubArray[hubnode] += authArray[outgoingnode]; 
						}
					}
				}
	             // END: Updating hub array using newly calculated authority array 
                
    	        //------------------------------------------------------------------------------------------------------

                
                //START: Scaling values of Authority and Hub array
                ScaleValues6550(authArray, nodeCount);
                ScaleValues6550(hubArray, nodeCount);
                //END: Scaling values of Authority and Hub array
                
                        
                iterationCountTracker++;
				
				if(!casecheckflag)
				{
                //Print current iteration
                System.out.println();
                System.out.print("iterationCount:    " + iterationCountTracker + " :");
                for(int i = 0; i < nodeCount; i++) {
                    System.out.printf(" A/H[%d]=%.7f/%.7f",i,authArray[i],hubArray[i]); 
                }}
			}while( checkDiffLessThanorEqualToErrorRate6550(authArray, prevAuthArray,errorRate, nodeCount) == false || checkDiffLessThanorEqualToErrorRate6550(hubArray, prevHubArray,errorRate, nodeCount) == false);
			
			
			if(casecheckflag)
			{
			//Print current iteration
			
            System.out.print("iterationCount    :" + iterationCountTracker);
			for(int i = 0; i < nodeCount; i++) {
				System.out.println();
                System.out.printf(" A/H[ %d]=%.7f/%.7f",i,authArray[i],hubArray[i]); 
            }
			}
			} //END CASE 2.2: nodeCount > maxnodeCount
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
	
	//Scale each authority and HUb value for each vertex in each iteration (Normalization)
	//Formula used is as follows: 
	//auth(i)= auth(i)/sqrt(sum( auth(0)^2+ auth(1)^2+ auth(2)^2+...+ auth(i)^2))
	//auth(i)= auth(i)/sqrt(sum( auth(0)^2+ auth(1)^2+ auth(2)^2+...+ auth(i)^2))
	public static void ScaleValues6550(double[] inputarray, int nodeCount) {
		double factor = 0.0;
        double sum = 0.0;
        for(int i = 0; i < nodeCount ; i++) {
            sum += inputarray[i]*inputarray[i];    
        }
        factor = Math.sqrt(sum); 
        for(int i = 0; i < nodeCount; i++) {
        	inputarray[i] = inputarray[i]/factor;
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