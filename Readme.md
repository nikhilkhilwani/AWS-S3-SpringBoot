# SpringBoot + S3 Application
***

##### Overview

This is **Spring Boot application** that demonstrates how to interact with **AWS S3** using Java.  
It provides REST APIs for performing common S3 operations such as:

- Uploading files
    
- Downloading files
    
- Listing files in a bucket
    
- Deleting files

***

##### Tech Stack

- **Java 21** 
    
- **Spring Boot** (Web, AWS SDK integration, DevTools)
    
- **Maven** (build tool)
    
- **Amazon S3** (cloud storage)

***

##### AWS Setup

1. Go to your AWS IAM dashboard
2. Click **Users**
3. Create new user
4. Name the user as per your liking
5. Assign it **S3FullAccess** permission
6. Download it's **accessKeys.csv** file

You'll need this file for connectiong AWS with SpringBoot Application

***

##### Setup & Installation of the Project

1. Clone the repository

	```bash
		git clone https://github.com/nikhilkhilwani/AWS-S3-SpringBoot.git  
	``` 
	
	```bash
		cd AWS-S3-SpringBoot  
	``` 

2. Configure AWS Credentials

		Update `src/main/resources/application.properties` with your AWS details:

```properties
		cloud.aws.credentials.access-key=YOUR_AWS_ACCESS_KEY
		cloud.aws.credentials.secret-key=YOUR_AWS_SECRET_KEY
		cloud.aws.region.static=us-east-1
		aws.bucket.name=your-bucket-name
```

	Also, update `src/main/java/com/example/S3DemoApplication/config/S3Config.java` with the region where your S3 bucket is located.

3. Build the Project

```bash
		./mvnw clean install
```

4. Run the Application

```bash
		java -jar target/S3DemoApplication-0.0.1-SNAPSHOT.jar
```

The app will start at **```http://localhost:8080/```**

***

##### API Endpoints

1. Upload a file

		post - http://localhost:8080/upload
	
	 Select a file via: `Body -> form-data -> file -> Select Files`<br><br>


2. Download a file

		get - http://localhost:8080/download/{filename}

3. Delete a file

		delete - http://localhost:8080/download/{filename}

4. View all existing files

		get - http://localhost:8080/files

5. Get a download link so anybody could download that file

		get - http://localhost:8080/presign/{filename}

6. Check if a file exists

		get - http://localhost:8080/exists/{filename}


***

##### License

This project is licensed under the MIT License.