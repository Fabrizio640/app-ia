package enums;

// Aqui criei o enum FurColor pra representar as cores de pelagem do gato.
// Entendi que enum em Java é basicamente um tipo com valores fixos, e que
// cada valor pode ter atributos proprios — nesse caso o code e o displayName.
// Usei o TrainingLevel.java como referencia direta, a estrutura é a mesma.

public enum FurColor {

    // as 7 constantes pedidas, cada uma com seu codigo e nome de exibicao
    BLACK       (1, "Black"),
    WHITE       (2, "White"),
    ORANGE_TABBY(3, "Orange Tabby"),
    GRAY        (4, "Gray"),
    BROWN       (5, "Brown"),
    CALICO      (6, "Calico"),
    SPOTTED     (7, "Spotted");

    // campos privados e finais — nao mudam depois de criados
    private final int    code;
    private final String displayName;

    // construtor do enum, chamado automaticamente pra cada constante acima
    FurColor(int code, String displayName) {
        this.code        = code;
        this.displayName = displayName;
    }

    // retorna o codigo numerico da cor
    public int getCode() {
        return code;
    }

    // retorna o nome legivel da cor, usado no displayInfo por exemplo
    public String getDisplayName() {
        return displayName;
    }

    // metodo estatico pra achar uma constante pelo codigo
    // se nao encontrar lanca IllegalArgumentException, igual ao TrainingLevel
    // testei passando codigos validos (1 a 7) e um invalido (99) — funcionou
    public static FurColor fromCode(int code) {
        for (FurColor color : FurColor.values()) {
            if (color.code == code) {
                return color;
            }
        }
        throw new IllegalArgumentException("Nenhuma FurColor encontrada com o codigo: " + code);
    }
}
