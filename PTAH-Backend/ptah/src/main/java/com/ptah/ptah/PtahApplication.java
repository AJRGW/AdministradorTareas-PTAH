package com.ptah.ptah;

import javax.crypto.SecretKey;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ptah.ptah.Excel.PruebaGeneracionExcel;
import com.ptah.ptah.PDFs.PruebaGeneracionPDFs;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

@SpringBootApplication
public class PtahApplication {

	public static void main(String[] args) throws Exception {
		SpringApplication.run(PtahApplication.class, args);
		
		/**
		String data = "RootPTAH1234.";
		CryptoUtil cryptoUtil = new CryptoUtil();
		SecretKey keySecret = cryptoUtil.generateKey(cryptoUtil.getPassword());
		String encodedString = cryptoUtil.encrypt(data, keySecret);
		String decodeString = cryptoUtil.decrypt(encodedString, keySecret);
		System.out.println("data = " + data);
		System.out.println("encrypt data: " + encodedString);
		System.out.println("decrypt data: " + decodeString);
		*/
		
		//PruebaGeneracionPDFs pruebaPDFs = new PruebaGeneracionPDFs();
		//pruebaPDFs.holaMundoPDF();
		
		//PruebaGeneracionExcel pruebaExcel = new PruebaGeneracionExcel();
		//pruebaExcel.holaMundoExcel();
	}

}
