(function injectScript() {
    try {
        const whiteList = ["tmall.com", "taobao.com"];
        const currentDomain = window.location.hostname;
        const isDomainInWhiteList = whiteList.some((domain) =>
            currentDomain.includes(domain)
        );
        const observer = new MutationObserver((mutationsList, observer) => {
            const targetNode = document.getElementById("tcodeSideBar");
            if (targetNode) {
                targetNode.remove();
                observer.disconnect();
            }
            const targetBtn = document.querySelector("body button");
            if (targetBtn && targetBtn.textContent.includes("打开淘宝")) {
                targetBtn.remove();
                observer.disconnect();
            }
        });
        const config = {
            attributes: true,
            childList: true,
            subtree: true,
            characterData: true,
        };
        if (isDomainInWhiteList) {
            observer.observe(document.documentElement, config);
            const targetNode = document.getElementById("tcodeSideBar");
            if (targetNode) targetNode.remove();
            const targetBtn = document.querySelector("body button");
            if (targetBtn && targetBtn.textContent.includes("打开淘宝")) targetBtn.remove();
        }
    } catch (error) {
        console.warn('injectScript 脚本执行失败 ', error);
    }
}())