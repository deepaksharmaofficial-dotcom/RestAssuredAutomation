package Understanding;

public class UnderstandingOfAutomationFlow {
	
	/*Framework Development slide content:

		Code
		Framework Development
		----------------------------
		Framework is - Maintain all project related files.

		Objectives
		---------------
		1) Re-usability
		2) Maintainability
		3) Readability
		
		✨ This captures the essence of why frameworks are built:

		Re-usability → Write once, use across multiple tests/projects.

		Maintainability → Easier to update and fix issues.

		Readability → Clear structure so anyone can understand and extend it.

		Since you’re building a Hospital Management System project, these three objectives are especially important.
		A well-structured framework will let you reuse modules (like authentication, patient records, appointment booking), 
		keep the code clean, and make it easier for others to collaborate.

		


		Here’s the text version of your Hybrid Driven – Phases slide content:

		Code
		Hybrid Driven
		Phases
		----------------
		1) Understanding requirement
		   - Functional specifications
		   - Swagger
		   
		✨ This outlines the first phase of a hybrid-driven framework approach:

		Functional specifications → Documenting what the system should do, the expected behavior, and business rules.

		Swagger → Using API documentation tools (like Swagger/OpenAPI) to clearly define endpoints, request/response formats,
		 and authentication methods.

		Together, these ensure that before you start coding or automating, you have a clear understanding of requirements and a 
		well-documented API contract.

		


		Here’s the text version of your Hybrid Driven – Phases slide content:

		Code
		Hybrid Driven

		Phases
		---------------
		1) Understanding requirement
		   - Functional specifications (static)
		   - Swagger

		2) Choose automation tool  - Rest Assured Library

		3) Design

		4) Development

		5) Execution + CI
		
		✨ This outlines the complete lifecycle of a Hybrid Driven framework:

		Requirement Analysis → Capture functional specs and API contracts (Swagger).

		Tool Selection → Pick the right automation tool (here, Rest Assured).

		Design → Plan test architecture, data handling, and reporting.

		Development → Implement reusable components, utilities, and test cases.

		Execution + CI → Run tests and integrate with Continuous Integration pipelines (like Jenkins, GitHub Actions).

		This approach blends data-driven and keyword-driven strategies, giving you flexibility and scalability.

		


		Here’s the text version of your test method skeleton:

		java
		@Test
		void test() {
		    // pre-re
		    // request type
		    // response validation
		}
		✨ This is a simple template structure for writing RestAssured tests:

		pre-re → Setup prerequisites (base URI, headers, authentication, test data).

		request type → Define the HTTP method (GET, POST, PUT, DELETE).

		response validation → Assert status codes, response body fields, and log results.

		This skeleton is a great starting point for organizing your test cases. You can expand each section depending on whether 
		you’re testing authentication, CRUD operations, or data-driven scenarios.

		
		---Today


		Here’s the text version of your Maven setup steps:

		Code
		Step 1: Create Maven Project

		Step 2: Update pom.xml with required dependencies.
		
		Step 3: Create Folder Structure.
		
		Step 4: Create Routes.Java -------> Contain Url's
		
		Step 5: Create userEndPoint.Java file ----------> CURD method implementations (Create,Update,Read and Delete = CURD)
		
		Inside the Round Bracket (this is a parameters)
		
		Step 6 : Create the Test Cases
		
		Step 7 : Create data driven test
				Excel sheet   data
				ExcelUtility
				Create testData in main directory
				Create DataProviders inside the Utility
				Data Driven Test Case in Api.test
				
		Step 8 : How to generate Etent Report
					Create new package into the api.utility.
					Add dependencies into the pom.xml
					testNg.xml file
					
		Step 9 : Add Logs
				log4j2 dependencies library
				log4j2.xml / configuration file  ---src/test/recources
				
		Step 10 : If you run the Maven Project from without the eclipse then need to install Maven on window/Mac
		
		 Run to outside the project means without eclipse software is know as CN/CD process.  CIA means git bash here/git GUI here
		 
		 doenload the maven.apache.org = apache-maven-3.9.16-bin.zip then unzip then copy to c drive and insdie the folder go to the bin and set their 
		 path into the environment variable
		 
		 Download and set
		 set JAVA_HOME=C:\Program Files\Java\jdk-21
		 mvn -v
		 
		To check dir "%JAVA_HOME%\bin\java.exe"
		
		Open CMD = Open Eclips right click on the main project and go to the properties and click on the resource.
		F:\RestAssuredAutomation
		copy this path and cd F:\RestAssuredAutomation into the path
		and also use dir after = cd F:\RestAssuredAutomation\dir
		
		or you can use cd F:\RestAssuredAutomation\  mvn test    enter same pom.xml file will execute on cmd terminal as same as eclipse 
					
		1) Execute tests using pom.xml within Eclipse  
2) Execute tests using pom.xml in command prompt  
3) Commit code in local repository (Git)  
4) Push your code to remote repository (GitHub)  
5) Run project in Jenkins (from Git/GitHub)



					GIT Commands
		
		CI Process
-------------
Pre-requisites
-------------
1) install git s/w
2) create an account with github.


Go to Project Location and right click and select git base here 

$ git init
Initialized empty Git repository in C:/Users/pavan/restAssuredTraining/PetStoreAutomation/.git/

$ git config --global user.name "pavan"  -- need to run only one time for tracking
$ git config --global user.email "pavanoltraining@gmail.com"  -- need to run only one time for tracking

Working Project loc: C:\Users\pavan\restAssuredTraining\PetStoreAutomation

1) git init   ---> create an empty local repository

2) git config --global user.name "your name"
   git config --global user.email "abc@gmail.com"

3) git status -- if red then it is unser untrack file and ready for staging area
4) if add all file then use git add -A  //  if need to add only specific file then use git add filename.java
if all files have same extension then use git add *.java

git add .
git commit -m "Initial commit"
git remote add origin <your-github-repo-url>
git push origin main

					
		
		✨ These are the foundation steps for any Java automation framework:

		Step 1 → Create a Maven project in your IDE (Eclipse/IntelliJ). This sets up the standard folder structure 
		(src/main/java, src/test/java, pom.xml).

		Step 2 → Add all required dependencies in pom.xml (e.g., RestAssured, TestNG, JSON, Faker). 
		Maven will automatically download and manage them.

		


		Here’s the text version of your Maven dependency block for reporting and Excel handling:

		xml
		<!-- https://mvnrepository.com/artifact/com.aventstack/extentreports -->
		<dependency>
		    <groupId>com.aventstack</groupId>
		    <artifactId>extentreports</artifactId>
		    <version>5.0.9</version>
		</dependency>

		<!-- https://mvnrepository.com/artifact/org.apache.poi/poi -->
		<dependency>
		    <groupId>org.apache.poi</groupId>
		    <artifactId>poi</artifactId>
		    <version>5.2.2</version>
		</dependency>

		<!-- https://mvnrepository.com/artifact/org.apache.poi/poi-ooxml -->
		<dependency>
		    <groupId>org.apache.poi</groupId>
		    <artifactId>poi-ooxml</artifactId>
		    <version>5.2.2</version>
		</dependency>
		✨ What these do:

		ExtentReports → Generates rich HTML reports for your TestNG + RestAssured tests (with logs, screenshots, and status tracking).

		Apache POI (poi + poi-ooxml) → Lets you read/write Excel files, useful for data-driven testing 
		(e.g., storing test data, user records, or API payloads).

		👉 Since you’re building a Hybrid Driven framework, these dependencies are essential:

		ExtentReports → for reporting & maintainability.

		Apache POI → for data-driven test execution. */		

}
