package whitebox.test;

public class ValidadorCNPJ {
    private static final int[] PESOS_PRIMEIRO_DV =
            {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

    private static final int[] PESOS_SEGUNDO_DV =
            {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

    public static boolean validar(String cnpj) {
        if (cnpj == null) return false;

        cnpj = cnpj.replace(".", "").replace("/", "").replace("-", "").toUpperCase();

        if (cnpj.length() != 14) return false;

        String base = cnpj.substring(0,12);

        String digitosInformados = cnpj.substring(12);

        if (!base.matches("[A-Z0-9]{12}")) return false;

        if (!digitosInformados.matches("[0-9]{2}")) return false;

        int primeiroDV = calcularDigito(base, PESOS_PRIMEIRO_DV);

        int segundoDV = calcularDigito(base + primeiroDV, PESOS_SEGUNDO_DV);

        String calculado = "" + primeiroDV + segundoDV;

        return calculado.equals(digitosInformados);
    }

    private static int calcularDigito(String caracteres, int[] pesos) {
        int soma = 0;
        for (int i=0; i<caracteres.length(); i++) {
            int valor = caracteres.charAt(i)-48;
            soma += valor * pesos[i];
        }
        int resto = soma % 11;

        if (resto < 2) return 0;

        return 11-resto;
    }
}