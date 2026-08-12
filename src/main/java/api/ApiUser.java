package api;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class ApiUser {

    private APIRequestContext request;

    public ApiUser() {
        // Initialize Playwright API request context with a base URL
        Playwright playwright = Playwright.create();
        this.request = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL("https://reqres.in"));
    }

    // GET request example: fetches a list of users
    public APIResponse getUserList() {
        return request.get("/api/users?page=2");
    }

    // POST request example: creates a new user
    public APIResponse createUser(String name, String job) {
        String jsonPayload = String.format("{\"name\": \"%s\", \"job\": \"%s\"}", name, job);
        return request.post("/api/users", RequestOptions.create().setData(jsonPayload));
    }
}