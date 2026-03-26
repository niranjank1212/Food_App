document.addEventListener("DOMContentLoaded",()=> {
  const alerts=document.querySelectorAll(".alert");
  alerts.forEach(a=>setTimeout(()=>a.classList.add("fade"),3000));
});