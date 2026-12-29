function getToken(){
    return localStorage.getItem("token");
}

function requireLogin(){
    const token = getToken();
    if(!token){
        window.alert("Please log in first");
        window.location.href = "/login/LoginPage.html"
        return null;
    }
    return token;
}

async function apiFetch(url,options={}){
    const token = getToken();
    const headers = {...(options.headers || {})};
    if(token){headers["Authorization"] = "Bearer "+token;}

    const resp = await fetch(url,{...options , headers});
    if(resp.status == 401){
        logout("token is out of date");
        throw new Error("Unauthorized");
    }
    if(resp.status == 403){
        window.alert("No enough power");
        throw new Error("Forbidden");
    }
    return resp;
}

async function identifyUser(){
    try{
        const resp = await apiFetch("/auth/user",{method:"GET",headers:{"Content-Type":"application/json"}});
        return await resp.json();
    }catch(error){
        console.log(error);
    }
}

async function identifyAdmin(){
    try{
        const resp = await apiFetch("/auth/admin",{method:"GET",headers:{"Content-Type":"application/json"}});
        return await resp.json();
    }catch(error){
        console.log(error);
    }
}

function logout(msg){
    localStorage.removeItem("token");
    window.alert(msg);
    window.location.href = "/login/LoginPage.html";
}