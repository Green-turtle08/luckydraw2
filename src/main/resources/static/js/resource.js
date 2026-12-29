async function getUsername(){
    const resp = await apiFetch("/resource/getusername",{
        method:"GET"
    });
    if(!resp.ok){
        throw new Error("fail to find user anme and "+await resp.text());
    }
    const data = await resp.json();
    return data.o;
}

async function getResource(){
    const resp = await apiFetch("/resource/getresource",{
        method:"GET"
    });
    if(!resp.ok){
        throw new Error("fail to connect to resource and "+await resp.text());
    }
    const resource = await resp.json();
    return resource.o;
}

async function gethardware(){
    const resp = await apiFetch("/resource/gethardware",{
        method:"GET"
    });
    if(!resp.ok){
        throw new Error("fail to connect to hardware and "+await resp.text());
    }
    const hardware = await resp.json();
    return hardware.o;
}

async function updateResource(tokens,cash,parameter){
    const resp= await apiFetch("/resource/updateresource",{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify({
            "tokens":tokens,
            "cash":cash,
            "parameter":parameter
        })
    });
    if(!resp.ok){
        throw new Error("fail to update resource/json");
    }
}

async function updateHardware(ram_level,ssd_level){
    const resp = await apiFetch("/resource/updatehardware",{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify({
            "ram_level":ram_level,
            "ssd_level":ssd_level
        })
    });
    if(!resp.ok){
        throw new Error("fail to update hardware infomation");
    }
}