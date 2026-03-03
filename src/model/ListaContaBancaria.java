package model;

import java.util.ArrayList;
import java.util.List;

public class ListaContaBancaria {

    //Classe responsável para acesso a Conta Bancária

    private List<ContaBancaria> conta = new ArrayList<>();

    //Método para adc conta ao banco
    public void addContaBancaria(ContaBancaria contaUser){
        conta.add(contaUser);
    }

    //Método para remover conta do banco
    public void removeContaBancaria(ContaBancaria contaUser){
        conta.remove(contaUser);
    }

    //Método para deposito
    public void deposito(String numeroDaConta, double valor){

        for(ContaBancaria cb : conta){
            if(cb.getAccountNumber().equalsIgnoreCase(numeroDaConta)){
                cb.deposit(valor);
                System.out.println("Valor Depositado com Sucesso!");
            }
        }
    }

    //Método para saque
    public void saque(String numeroDaConta, double valor){

        for(ContaBancaria cb : conta){
            if(cb.getAccountNumber().equalsIgnoreCase(numeroDaConta)){
                cb.withdraw(valor);
                System.out.println("Valor Sacado com Sucesso!");
            }
        }
    }

    //Método para ver lista de clientes
    public void showLista_bancaria (){

        for (ContaBancaria cb : conta){
            cb.showInformation();
        }
    }

    //Método para buscar cliente
    public void buscarConta(String numeroConta){

        for(ContaBancaria cb : conta){
            if(cb.getAccountNumber().equalsIgnoreCase(numeroConta)){
                cb.showInformation();
            }
        }
    }

}
