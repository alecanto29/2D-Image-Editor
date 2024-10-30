package ch.supsi.backend.dataAccess.ExstensionsIO;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Compatibility {
    String [] value();
}
