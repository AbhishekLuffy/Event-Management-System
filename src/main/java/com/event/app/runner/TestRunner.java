//package com.event.app.runner;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringBootConfiguration;
//import org.springframework.stereotype.Component;
//
//import com.event.app.entity.Role;
//import com.event.app.entity.User;
//import com.event.app.entity.UserRole;
//import com.event.app.enums.RoleName;
//import com.event.app.repository.RoleRepository;
//import com.event.app.repository.UserRepository;
//import com.event.app.repository.UserRoleRepository;
//
//@Component
//public class TestRunner implements CommandLineRunner {
//
//	@Autowired
//	private UserRepository urepo;
//	
//	@Autowired
//	private UserRoleRepository urrepo;
//	
//	@Autowired
//	private RoleRepository rrepo;
//	
//	
//	@Override
//	public void run(String... args) throws Exception {
//		
//		User user = new User();
//		user.setFullName("Praveen S");
//		user.setEmail("praveen@gmail.com");
//		user.setPhone("7372920473");
//		user.setPassword("1234");
//		user.setAccountStatus("Active");
//		
//		user = urepo.save(user);
//		
//		
//		Role role = new Role();
//		
//		role.setRoleName(RoleName.CUSTOMER);
//		
//		role = rrepo.save(role);
//		
//		UserRole userRole = new UserRole();
//		
//		userRole.setUser(user);
//		userRole.setRole(role);
//		
//		userRole = urrepo.save(userRole);
//		
//		System.out.println("User and Role mapped successfully!");
//	}
//
//}
