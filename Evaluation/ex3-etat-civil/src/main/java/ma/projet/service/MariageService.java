package ma.projet.service;

import ma.projet.beans.Mariage;

public class MariageService extends ServiceBase<Mariage> {
    @Override protected Class<Mariage> getEntityClass(){ return Mariage.class; }
}
