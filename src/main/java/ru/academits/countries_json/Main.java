package ru.academits.countries_json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();

        try {
            List<Country> countries = mapper.readValue(new File("src/main/resources/countries.json"), new TypeReference<List<Country>>() {
            });

            long sumPopulation = countries.stream()
                    .mapToLong(Country::getPopulation)
                    .sum();

            System.out.println("Суммарная численность стран = " + sumPopulation);

            List<Currency> uniqueCurrencies = countries.stream()
                    .filter(country -> country.getCurrencies() != null)
                    .flatMap(country -> country.getCurrencies().stream())
                    .distinct()
                    .toList();

            System.out.println("Перечень всех валют: " + uniqueCurrencies);

            final int MIN_POPULATION = 1000000;

            List<Country> largeCountries = countries.stream()
                    .filter(country -> country.getPopulation() >= MIN_POPULATION)
                    .toList();

            mapper.writeValue(new File("result.json"), largeCountries);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при работе программы", e);
        }
    }
}
