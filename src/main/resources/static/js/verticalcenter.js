function adjustVerticalHeight(wrapper,content){
    let viewHeight = window.innerHeight || document.documentElement.clientHeight;
    let contentHeight = content.offsetHeight;
    let pad = Math.max(0,(viewHeight-contentHeight)/2);
    wrapper.style.paddingTop = pad + "px";
    wrapper.style.paddingBottom = pad + "px";
}

function verticalCenter(wrapper,content){
    adjustVerticalHeight(wrapper,content);
    window.addEventListener('resize',()=>{adjustVerticalHeight(wrapper,content)});
}