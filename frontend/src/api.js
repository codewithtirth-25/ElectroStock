const BASE='http://localhost:8080/api';
export function token(){return localStorage.getItem('token');}
export async function api(path,options={}){
 const res=await fetch(BASE+path,{...options,headers:{'Content-Type':'application/json',...(token()?{Authorization:`Bearer ${token()}`}:{ }),...(options.headers||{})}});
 if(!res.ok){const msg=await res.text();throw new Error(msg||`Request failed: ${res.status}`);}
 if(res.status===204)return null;return res.json();
}
