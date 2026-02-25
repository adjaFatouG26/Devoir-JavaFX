public double calculerTotal(List<model.LignePanier> lignes){

    double total = 0;

    for(model.LignePanier l : lignes){

        total += l.getQuantity() * 100;

    }

    return total;
}

void main() {
}