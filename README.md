A spring boot app that uses Google oauth2 as an authentication provider.

As per most spring boot features this is seamlessly handled by including a starter 
project dependency and a bit of config.

Go to http://localhost:8081 to see the unprotected page and anywhere else e.g. 
http://localhost:8081/profile where you'll be redirected to Google's login flow then
back to something like this:

![img.png](img.png)