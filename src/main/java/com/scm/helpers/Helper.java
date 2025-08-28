package com.scm.helpers;


import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;

public class Helper {

    @SuppressWarnings("null")
    public static String getEmailOfLoggedInUser(Authentication authentication){

      
        //if logged in using email password how to retreive the email
        if(authentication instanceof OAuth2AuthenticationToken){


          var aOAuth2AuthenticationToken = (OAuth2AuthenticationToken)authentication;
          var clientId = aOAuth2AuthenticationToken.getAuthorizedClientRegistrationId();

          var oauth2User = (OAuth2User)authentication.getPrincipal();
          String username="";

          if(clientId.equalsIgnoreCase("google"))
          {

             //sign in with google
             System.out.println("Getting email from google");
             username=oauth2User.getAttribute("email").toString();

          }
          else if(clientId.equalsIgnoreCase("github"))
          {

             //sign in with githib
            System.out.println("Getting email from github");
            username = oauth2User.getAttribute("email") != null ?oauth2User.getAttribute("email").toString() :
              oauth2User.getAttribute("login").toString()+"@gamil.com";

          }

          //signn with facebook
          return username;

        } else {
            System.out.println("Getting data from local database");
            return authentication.getName();
        }

    }

}
