package edu.mce.kavya.mobileshop.utils;

import java.util.function.Predicate;

import edu.mce.kavya.mobileshop.models.Mobile;

public class BrandFilter {
        public static class brandFilter implements Predicate<Mobile> {

            private void BrandFilter(String brand) {

            }

            private String brand = "";

            {
                this.brand = brand;
            }
            @Override
            public boolean test (Mobile Mobile) {
                return Mobile.getBrand().equals(this.brand);
            }

        }
}
