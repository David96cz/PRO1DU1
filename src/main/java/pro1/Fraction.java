package pro1;

public class Fraction {
    private final long numerator;
    private final long denominator;

    public Fraction(long n, long d) {
        if (d == 0) throw new ArithmeticException("Denominator cannot be zero");
        long common = NumericUtils.gcd(n, d);
        long sign = d < 0 ? -1 : 1;
        this.numerator = sign * (n / common);
        this.denominator = Math.abs(d / common);
    }

    public Fraction add(Fraction other) {
        return new Fraction(
                this.numerator * other.denominator + other.numerator * this.denominator,
                this.denominator * other.denominator
        );
    }

    public static Fraction parse(String input) {
        String[] parts = input.trim().split("\\+");
        Fraction result = new Fraction(0, 1);

        for (String part : parts) {
            part = part.trim();
            if (part.endsWith("%")) {
                long val = Long.parseLong(part.replace("%", "").trim());
                result = result.add(new Fraction(val, 100));
            } else if (part.contains("/")) {
                String[] div = part.split("/");
                result = result.add(new Fraction(
                        Long.parseLong(div[0].trim()),
                        Long.parseLong(div[1].trim())
                ));
            } else {
                result = result.add(new Fraction(Long.parseLong(part), 1));
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return numerator + " / " + denominator;
    }
}