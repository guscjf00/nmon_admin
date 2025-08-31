package com.nmon.app.firebase.service;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.nmon.app.job.entity.MemberToken;
import com.nmon.app.job.repository.MemberTokenRepositoryCrud;

// firebase_server_key = firebase project > cloud messaging > server key

@Service
public class AndroidPushNotificationsService {
	
	@Autowired
	private MemberTokenRepositoryCrud memberTokenRepositoryCrud;
	
	@Value("${firebase_server_key}")
    private String firebase_server_key;
    private static final String firebase_api_url="https://fcm.googleapis.com/fcm/send";

    @Async
    public CompletableFuture<String> send(HttpEntity<String> entity) {

        RestTemplate restTemplate = new RestTemplate();

        ArrayList<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();

        interceptors.add(new HeaderRequestInterceptor("Authorization",  "key=" + firebase_server_key));
        interceptors.add(new HeaderRequestInterceptor("Content-Type", "application/json; UTF-8 "));
        restTemplate.setInterceptors(interceptors);

        String firebaseResponse = restTemplate.postForObject(firebase_api_url, entity, String.class);

        return CompletableFuture.completedFuture(firebaseResponse);
    }
    
    public void send(String title, String contents) {
    	LocalDate localDate = LocalDate.now();

    	List<String> tokenlist = new ArrayList<String>();
    	
    	memberTokenRepositoryCrud.findAll().forEach(new Consumer<MemberToken>() {
    		public void accept(MemberToken data) {
    			tokenlist.add(data.getToken());
    		}
		});
    	
        //String sampleData[] = {"fS9bzlXWyp0:APA91bEY5XRQ8XjKFoX0EkoK_0FnjjwRXMjbD9cDd2dPuoG7vd8HrXWZqhPSIF6ibJgseMdM0MStuKmyr7Hni2wE0aYEsLDm0241Taz1PE7KMafcPFdz3thxK8FSNql_jr_RLN9KSsYy"};

        JSONObject body = new JSONObject();

//        for(int i=0; i<sampleData.length; i++){
//            tokenlist.add(sampleData[i]);
//        }

        JSONArray array = new JSONArray();

        for(int i=0; i<tokenlist.size(); i++) {
        	array.add(tokenlist.get(i));
            //array.put(tokenlist.get(i));
        }

        
        
		try {
			body.put("registration_ids", array);

	        JSONObject notification = new JSONObject();
	        title = URLEncoder.encode(title,"UTF-8");
	        contents = URLEncoder.encode(contents,"UTF-8");

	        notification.put("title",title);
	        notification.put("body",contents);

	        body.put("notification", notification);

	        String notifications = body.toString();
			//notifications = AndroidPushPeriodicNotifications.PeriodicNotificationJson();
			
			HttpEntity<String> request = new HttpEntity<>(notifications);

	        CompletableFuture<String> pushNotification = this.send(request);
	        CompletableFuture.allOf(pushNotification).join();
	        
	        String firebaseResponse = pushNotification.get();
		} catch (InterruptedException e){
			e.printStackTrace();
        } catch (ExecutionException e){
        	e.printStackTrace();
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
}