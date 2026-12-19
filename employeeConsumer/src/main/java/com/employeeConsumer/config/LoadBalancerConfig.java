package com.employeeConsumer.config;



import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.CompletionContext;
import org.springframework.cloud.client.loadbalancer.LoadBalancerLifecycle;
import org.springframework.cloud.client.loadbalancer.Request;
import org.springframework.cloud.client.loadbalancer.RequestDataContext;
import org.springframework.cloud.client.loadbalancer.Response;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ClientResponse;

@Configuration
public class LoadBalancerConfig {

    @Bean
    public LoadBalancerLifecycle<RequestDataContext,
            ClientResponse, ServiceInstance> loadBalancerLifecycle() {

        return new LoadBalancerLifecycle<RequestDataContext,  ClientResponse, ServiceInstance>() {

            @Override
            public void onStart(Request<RequestDataContext> request) {
                // Request started
            }

            @Override
            public void onStartRequest(
                    Request<RequestDataContext> request,
                    Response<ServiceInstance> response) {

                if (response != null && response.getServer() != null) {

                    ServiceInstance instance = response.getServer();

                    System.out.println("================================");
                    System.out.println("Selected Instance Details");
                    System.out.println("Host : " + instance.getHost());
                    System.out.println("Port : " + instance.getPort());
                    System.out.println("URI  : " + instance.getUri());
                    System.out.println("================================");
                }
            }

           

			@Override
			public void onComplete(
					CompletionContext<ClientResponse, ServiceInstance, RequestDataContext> completionContext) {
				// TODO Auto-generated method stub
				
			}
        };
    }
}
