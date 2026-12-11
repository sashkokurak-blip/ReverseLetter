public class ReverseLetter {
    private String checks;

    public ReverseLetter(String checks) {
        this.checks = checks;
    }

    public String reverseLetter() {
        if (checks == null) {
            return "";
        } else {
            char[] chars = checks.toCharArray();
            int left = 0;
            int right = chars.length - 1;

            if (!checks.isEmpty()) {
                if (checks.length() > 1) {
                    while (left < right) {
                        if (!Character.isLetter(chars[left])) {
                            left++;                     // сдвигаем указатели навстречу
                        } else if (!Character.isLetter(chars[right])) {
                            right--;
                        } else {
                            char tmp = chars[left];     // меняем местами края
                            chars[left] = chars[right];
                            chars[right] = tmp;
                            left++;                     // сдвигаем указатели навстречу
                            right--;
                        }
                    }
                    return new String(chars);
                } else {
                    return checks;
                }
            } else {
                return "";
            }
        }
    }
}
