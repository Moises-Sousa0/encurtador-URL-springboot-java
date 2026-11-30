\# Regras de negócio



* cada url cadastrada deve possuir um ID
* o id deve ser convertido em um código Base62
* o código base62 deve identificar uma única url original
* a url original deve ser mantida sem alterações
* um código curto existente deve redirecionar para a url original associada
* um código curto inexistente deve resultar em uma resposta de link não encontrado
* quando uma url original já estiver cadastrada, a api retorna o link curto já existente 
* 

