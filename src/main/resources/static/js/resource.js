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

async function getHardware(){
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

async function updateRAM(){
    const resp = await apiFetch("/resource/updateram",{
        method:"POST"
    });
    if(!resp.ok){
        throw new Error("fail to update the RAM");
    }
}

async function updateSSD(){
    const resp = await apiFetch("/resource/updatessd",{
        method:"POST"
    });
    if(!resp.ok){
        throw new Error("fail to update SSD");
    }
}