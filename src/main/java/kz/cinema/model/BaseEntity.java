package kz.cinema.model;
public abstract class BaseEntity {
    private long id;
    protected BaseEntity(long id) { this.id=id; }
    public long getId(){return id;} public void setId(long id){if(id<0)throw new IllegalArgumentException("ID не может быть отрицательным");this.id=id;}
}
