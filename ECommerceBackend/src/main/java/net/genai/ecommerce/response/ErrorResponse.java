package net.genai.ecommerce.response;

public class ErrorResponse {
    private String error;

    public ErrorResponse(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void seterror(String error) {
        this.error = error;
    }

}
