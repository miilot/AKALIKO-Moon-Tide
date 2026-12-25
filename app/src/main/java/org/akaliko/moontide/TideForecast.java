package org.akaliko.moontide;

import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

public final class TideForecast {
    public static Result fromJson(JSONObject forecast, long nowMillis, long maxAgeMillis) throws Exception {
        if (forecast == null) {
            throw new IllegalArgumentException("Missing forecast");
        }
        JSONObject hourly = forecast.getJSONObject("hourly");
        JSONArray times = hourly.getJSONArray("time");
        JSONArray values = hourly.getJSONArray("sea_level_height_msl");
        if (times.length() != values.length() || times.length() == 0) {
            throw new IllegalArgumentException("Invalid forecast series");
        }

        int currentIndex = -1;
        double high = Double.NaN;
        double low = Double.NaN;
        for (int i = 0; i < times.length(); i++) {
            if (values.isNull(i)) {
                continue;
            }
            double value = values.getDouble(i);
            if (Double.isNaN(high) || value > high) {
                high = value;
            }
            if (Double.isNaN(low) || value < low) {
                low = value;
            }
        }

        String now = java.time.LocalDateTime
                .ofInstant(java.time.Instant.ofEpochMilli(nowMillis), java.time.ZoneId.of("Asia/Bangkok"))
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:00"));
        for (int i = 0; i < times.length(); i++) {
            if (now.equals(times.getString(i))) {
                currentIndex = i;
                break;
            }
        }
        if (currentIndex < 0) {
            throw new IllegalArgumentException("Forecast does not include the current hour");
        }
        if (values.isNull(currentIndex)) {
            throw new IllegalArgumentException("Current forecast value is missing");
        }
        if (Double.isNaN(high) || Double.isNaN(low)) {
            throw new IllegalArgumentException("Forecast has no numeric values");
        }

        double current = values.getDouble(currentIndex);
        return new Result(current, high, low);
    }

    public static Result fromValues(double[] values, int currentIndex) {
        if (values == null || values.length == 0 || currentIndex < 0 || currentIndex >= values.length) {
            throw new IllegalArgumentException("Invalid forecast values");
        }
        double high = Double.NaN;
        double low = Double.NaN;
        for (double value : values) {
            if (Double.isNaN(value)) {
                continue;
            }
            if (Double.isNaN(high) || value > high) {
                high = value;
            }
            if (Double.isNaN(low) || value < low) {
                low = value;
            }
        }
        if (Double.isNaN(values[currentIndex]) || Double.isNaN(high) || Double.isNaN(low)) {
            throw new IllegalArgumentException("Forecast has no numeric values");
        }
        return new Result(values[currentIndex], high, low);
    }

    public static final class Result {
        public final double current;
        public final double high;
        public final double low;

        Result(double current, double high, double low) {
            this.current = current;
            this.high = high;
            this.low = low;
        }

        public String currentText() {
            return String.format(Locale.US, "%.2f m", current);
        }

        public String highText() {
            return String.format(Locale.US, "HIGH %.2f m", high);
        }

        public String lowText() {
            return String.format(Locale.US, "LOW %.2f m", low);
        }
    }

    private TideForecast() {}
}
