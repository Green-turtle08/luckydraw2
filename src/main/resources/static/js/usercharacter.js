async function connectController(url,charactername){
     const resp = await apiFetch(url,{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify({
            "charactername":charactername
        })
     });
     const data = await resp.json();
     if(data.code !== "200"){
        throw new Error(data.message);
     }
     return data.o;
}

async function getLevel(charactername){
    return await connectController("/usercharacter/getlevel",charactername);
}
async function hasHarness(charactername){
    return await connectController("/usercharacter/hasharness",charactername);
}
async function equipHarness(charactername){
    return await connectController("/usercharacter/equipharness",charactername);
}
async function gainCharacter(charactername){
    return await connectController("/usercharacter/gaincharacter",charactername);
}
async function levelUp(charactername){
    return await connectController("/usercharacter/levelup",charactername);
}
async function gainHarness(charactername){
    return await connectController("/usercharacter/gainharness",charactername);
}
async function putOnHarness(charactername){
    return await connectController("/usercharacter/putonharness",charactername);
}
async function takeOffHarness(charactername){
    return await connectController("/usercharacter/takeoffharness",charactername);
}
async function hasCharacter(charactername){
    return await connectController("/usercharacter/hascharacter",charactername);
}
