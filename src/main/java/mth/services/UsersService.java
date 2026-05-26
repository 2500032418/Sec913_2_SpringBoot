package mth.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Student;
import mth.models.Users;
import mth.repository.StudentRepository;
import mth.repository.UsersRepository;

@Service
public class UsersService {
	@Autowired
	UsersRepository UR;
	
	@Autowired
	JwtService JWT;

	@Autowired
	StudentRepository SR;
	
	
	
	public Object signup(Users U)
	{
		Map<String, Object> response = new HashMap<>();
		try
		{
			Object id = UR.checkByEmail(U.getEmail());
			if(id != null)
			{				
				response.put("code", 501);
				response.put("message", "Email ID already registered");
			}
			else
			{
				// Use the role from request, but restrict signup to Teacher(1) and Student(2) only
				// Admin(0) must be created directly via SQL for security
				int requestedRole = U.getRole();
				if(requestedRole < 1 || requestedRole > 2) {
					U.setRole(1);  // Default to Teacher if invalid role
				}
				U.setStatus(1);		//Make the status of the user as active
				
				UR.save(U);			//Insert into the database table (users)
				
				response.put("code", 200);
				response.put("role", U.getRole());
				response.put("message", "User account has been created.");
			}
		}catch(Exception e)
		{
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
	
	public Object signin(Map<String, Object> data)
	{
		Map<String, Object> response = new HashMap<>();
		try
		{
			Object roleFromDb = UR.validateCredentials(data.get("username").toString(), data.get("password").toString()); 	//Validate user name and password
			if(roleFromDb != null)
			{
				int dbRole = Integer.parseInt(roleFromDb.toString());
				
				// If role parameter is provided, check it matches; otherwise auto-detect
				if(data.containsKey("role")) {
					int selectedRole = Integer.parseInt(data.get("role").toString());
					if(dbRole != selectedRole)
					{
						String roleName = selectedRole == 0 ? "Admin" : selectedRole == 1 ? "Teacher" : "Student";
						response.put("code", 403);
						response.put("message", "Access denied. This account is not registered as " + roleName + ".");
						return response;
					}
				}
				
				response.put("code", 200);
				response.put("role", dbRole);
				response.put("jwt", JWT.generateJWT(data.get("username"), roleFromDb)); //Generate JWT token and return as response

				// If student, look up their student record ID by email
				if(dbRole == 2) {
					Student student = SR.findByEmail(data.get("username").toString());
					if(student != null) {
						response.put("studentId", student.getId());
					}
				}
			}
			else
			{
				response.put("code", 404);
				response.put("message", "Invalid Credentials!");
			}
		}catch(Exception e)
		{
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	
}

	
	

