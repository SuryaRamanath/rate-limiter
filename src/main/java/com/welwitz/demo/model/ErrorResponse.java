package com.welwitz.demo.model;




public class ErrorResponse {
    private int status;
    private String error;
    private String message;
    private String path;
    private String timestamp;

    //create gettters and setters and to string and hashcode and equals
    public ErrorResponse() {
    }

    public ErrorResponse(int status, String error, String message, String path, String timestamp) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "ErrorResponse{" +
                "status=" + status +
                ", error='" + error + '\'' +
                ", message='" + message + '\'' +
                ", path='" + path + '\'' +
                ", timestamp='" + timestamp + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ErrorResponse)) return false;

        ErrorResponse that = (ErrorResponse) o;

        if (status != that.status) return false;
        if (!error.equals(that.error)) return false;
        if (!message.equals(that.message)) return false;
        if (!path.equals(that.path)) return false;
        return timestamp.equals(that.timestamp);
    }

    @Override
    public int hashCode() {
        int result = status;
        result = 31 * result + error.hashCode();
        result = 31 * result + message.hashCode();
        result = 31 * result + path.hashCode();
        result = 31 * result + timestamp.hashCode();
        return result;
    }
}