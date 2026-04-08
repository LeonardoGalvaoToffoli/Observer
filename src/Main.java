import interfaces.Observer;
import model.Loja;
import model.ClienteInteressado;

void main() {
    Loja loja = new Loja("Loja do Léo ");

    Observer cliente1 = new ClienteInteressado("Ana");
    Observer cliente2 = new ClienteInteressado("Ben");
    Observer cliente3 = new ClienteInteressado("Daniel");

    loja.adicionarCliente(cliente1);
    loja.adicionarCliente(cliente2);
    loja.adicionarCliente(cliente3);

    loja.publicarProduto("Computador");

    loja.removerCliente(cliente2);

    loja.publicarProduto("Celular");
}

