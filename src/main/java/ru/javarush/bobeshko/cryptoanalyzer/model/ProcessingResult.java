package ru.javarush.bobeshko.cryptoanalyzer.model;

public class ProcessingResult {

    private final boolean success;
    private final String result;
    private final String message;
    private final String inputPreview;
    private final String outputPreview;

    public ProcessingResult(boolean success, String result, String message, String inputPreview, String outputPreview) {
        this.success = success;
        this.result = result;
        this.message = message;
        this.inputPreview = inputPreview;
        this.outputPreview = outputPreview;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getResult() {
        return result;
    }

    public String getMessage() {
        return message;
    }

    public String getInputPreview() {
        return inputPreview;
    }

    public String getOutputPreview() {
        return outputPreview;
    }
}
