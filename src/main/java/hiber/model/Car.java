package hiber.model;

import javax.persistence.*;

@Entity
@Table(name="cars")
public class Car {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    String model;

    @Column (nullable = false, length = 100)
    int series;
    public Car(){}

    public Car(String model, int series) {
        this.model = model;
        this.series = series;
    }


    public Long getId() {
        return id;
    }

    public int getSeries() {
        return series;
    }

    public String getModel() {
        return model;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setSeries(int series) {
        this.series = series;
    }
}
