function getReward(rewards){
    if(!rewards){return "None";}
    switch(rewards.type){
        case "harness":return `${rewards.harness.harnessname}\n(${rewards.harness.rarity})`;
        case "token":return `${rewards.amount}M\nToken`;
        case "cash":return `${rewards.amount}\nDollar`;
        case "parameter":return `${rewards.amount}B\nParameter`;
        default: return "Error\nFail to get reward";
    }
}

function getRewardRepeatedly(rewards){
    if(!rewards){
        return "NoneNone";
    }
    const [former,latter] = rewards;
    if(former.type !== "harness"){
        throw new Error("The form is incorrect in repleacement");
    }
    return getReward(former)+"\nRepeated\n"+getReward(latter);
}

async function drawInOnce(){
    const resp = await apiFetch("/draw/drawonce",{
        method:"POST"
    });
    if(!resp.ok){
        throw new Error("fail to draw and "+await resp.text());
    }
    const data = await resp.json();
    return data.o;
}

async function drawInTenth(){
    const resp = await apiFetch("/draw/drawtenth",{
        method:"POST"
    });
    if(!resp.ok){
        throw new Error("fail to draw and "+await resp.text());
    }
    const data = await resp.json();
    return data.o;
}

async function getEpicGuarantee(){
    const resp = await apiFetch("/draw/getepicguarantee",{
        method:"POST"
    });
    if(!resp.ok){
        throw new Error("Fail to get epic guarantee and"+ await resp.text());
    }
    const data = await resp.json();
    return data.o;
}

async function getLegendaryGuarantee(){
    const resp = await apiFetch("/draw/getlegendaryguarantee",{
        method:"POST"
    });
    if(!resp.ok){
        throw new Error("Fail to get legendary guarantee and"+ await resp.text());
    }
    const data = await resp.json();
    return data.o;
}