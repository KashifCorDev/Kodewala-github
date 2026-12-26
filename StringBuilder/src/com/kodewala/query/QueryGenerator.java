package com.kodewala.query;

public class QueryGenerator {

	public StringBuilder generateQuery(int salary, String empID)
	
	{
	
		StringBuilder query = new StringBuilder("Select * from employee");
		/*create query as object*/
		
		if (salary >0)
		{
			query.append("where salary " + salary+ ";");/*by using .append
				we able to modify the existing object without creating new object
			*/
		}
		
		else if (empID != null) {
			
			query.append("where empID=" + empID + ";");
			//modifying existing object
		}
		else {
			query.append(";");
		}
		return query;
	}
	
}
