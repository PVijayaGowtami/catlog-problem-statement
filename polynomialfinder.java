import java.io.*;
import java.util.*;
import java.util.Base64;
import org.json.JSONObject;

public class SecretFinder {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim()); // number of points

        List<Double> xVals = new ArrayList<>();
        List<Double> yVals = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String jsonLine = br.readLine().trim();
            JSONObject obj = new JSONObject(jsonLine);

            double x = obj.getDouble("x");

            // Decode y from Base64 to number
            String yEncoded = obj.getString("y");
            byte[] decodedBytes = Base64.getDecoder().decode(yEncoded);
            String yStr = new String(decodedBytes).trim();
            double y = Double.parseDouble(yStr);

            xVals.add(x);
            yVals.add(y);
        }

        double secret = lagrangeInterpolationAtZero(xVals, yVals);
        System.out.println(Math.round(secret)); // rounding if integer expected
    }

    private static double lagrangeInterpolationAtZero(List<Double> x, List<Double> y) {
        int n = x.size();
        double result = 0;

        for (int i = 0; i < n; i++) {
            double term = y.get(i);
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    term *= (0 - x.get(j)) / (x.get(i) - x.get(j));
                }
            }
            result += term;
        }
        return result;
    }
}
