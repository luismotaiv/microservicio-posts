package com.gateway.config;

import java.util.List;

import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import reactor.core.publisher.Flux;

@Configuration
public class LoadBalancerConfig {
	
	/*
	 * TESTEAR EL GATEWAY Y EL LOAD BALANCER
	 * ENDPOINT: http://localhost:8080/producto/api/v1/async
	 * 
	 * Y VERIFICAR QUE ESTA CORRIENDO EL REQUEST EN DIFERENTES PUERTOS
	 * */

	@Bean
	ServiceInstanceListSupplier serviceInstanceListSupplier() {
		System.out.println("CONFIGURANDO INSTANCIAS DEL LOAD BALANCER");
		
		return new ServiceInstanceListSupplier() {
			
			@Override
			public Flux<List<ServiceInstance>> get() {
				List<ServiceInstance> instances = List.of(
						new DefaultServiceInstance(
								"producto1",
								"producto-service-gateway",
								"localhost",
								7575,
								false
								),
						new DefaultServiceInstance(
								"producto2",
								"producto-service-gateway",
								"localhost",
								7676,
								false
								),
						new DefaultServiceInstance(
								"producto3",
								"producto-service-gateway",
								"localhost",
								7777,
								false
								)
						);
				return Flux.just(instances);
			}
			
			@Override
			public String getServiceId() {
				return "producto-service-gateway";
			}
		};
	}
}
