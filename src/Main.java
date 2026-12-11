//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String checks = "J@va the be$t!123";
        reverseLetter(checks);
    }

    public static void reverseLetter(String checks) {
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
                System.out.println(new String(chars));
            } else {
                System.out.println("ОШИБКА! Строка не может состоять из одного символа!");
            }
        } else {
            System.out.println("ОШИБКА! Строка пустая!");
        }
    }
}