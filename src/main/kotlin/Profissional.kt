package org.example

class Profissional (
    id : Int,
    nome : String,
    cpf: String,
    val profissao : String
)
    : Pessoa (id, nome, cpf)
