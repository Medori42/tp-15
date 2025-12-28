Remove-Item .git -Recurse -Force -ErrorAction SilentlyContinue
git init
git config user.name "Medori42"
git config user.email "medori42@github.com"
git add .
git commit -m "last commit"
for ($i=1; $i -le 39; $i++) {
   Add-Content -Path "README.md" -Value " "
   git add README.md
   git commit -m "last commit"
}
git branch -M main
git remote add origin https://github.com/Medori42/tp-15.git
git push -u origin main
