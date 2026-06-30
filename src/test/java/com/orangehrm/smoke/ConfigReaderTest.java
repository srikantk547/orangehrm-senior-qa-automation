package com.orangehrm.smoke;

import com.orangehrm.config.ConfigReader;
import org.testng.annotations.Test;

    public class ConfigReaderTest {

        @Test

        public void readPropertyTest() {

            System.out.println(ConfigReader.getProperty("browser"));

            System.out.println(ConfigReader.getProperty("base.url"));

        }

    }

