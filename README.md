Got it—here’s a clean step-by-step you can follow:

1. Download the project

* Go to the repository page titled **“user-crud”** and click **Code → Download ZIP**.

2. Extract the ZIP

* Unzip it to a simple path (e.g., `C:\projects\user-crud` or `~/projects/user-crud`).

3. Open Eclipse

* Launch Eclipse (IDE for Java / Eclipse STS).

4. Import the project

* Click **File → Import…**
* If it’s a Maven project (most common): choose **Maven → Existing Maven Projects → Next**, then **Root Directory → Browse** to the unzipped folder, **Finish**.
* If it’s a plain Java project: choose **General → Existing Projects into Workspace → Next**, select the folder, **Finish**.

5. Let Eclipse build

* Wait for dependencies to download and the index/build to finish.
* If needed, right-click the project → **Maven → Update Project…** (check *Force Update of Snapshots/Releases*) → **OK**.

6. Run the app

* For Spring Boot: open the class with `@SpringBootApplication`, right-click → **Run As → Java Application** (or **Spring Boot App** if using STS).
* For a standard Java main: right-click the main class → **Run As → Java Application**.

7. Verify it’s running

* Check the **Console** for “Started …” message.
* If it exposes a web API/UI, open the shown URL (often `http://localhost:8080`).

**Optional fixes if something breaks**

* Java version mismatch: right-click project → **Properties → Java Compiler** and set the correct level; also check **Project Facets**.
* Port already in use: change `server.port` in `application.properties` (e.g., `server.port=8081`).
* Missing deps: **Project → Clean…**, then **Maven → Update Project…** again.
