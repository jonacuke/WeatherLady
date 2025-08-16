package Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity


public class Location {
    @Id
    private UUID id;//universal unique identifier,
    // ndryshe nga long kjo ka nje madhesi prej 16 bytes ose 128 bite

    private String city;
    private String region;
    private String country;
    private double latitude;//koordinatat gjeografike
    private double logtitude;

    public Location(){

    }

    public Location(UUID id, String city, String region, String country, double latitude, double logtitude) {
        this.id = id;
        this.city = city;
        this.region = region;
        this.country = country;
        this.latitude = latitude;
        this.logtitude = logtitude;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLogtitude() {
        return logtitude;
    }

    public void setLogtitude(double logtitude) {
        this.logtitude = logtitude;
    }

    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", region='" + region + '\'' +
                ", country='" + country + '\'' +
                ", latitude=" + latitude +
                ", logtitude=" + logtitude +
                '}';
    }
}
