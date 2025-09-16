package org.example

import java.math.BigDecimal

class Profissional (
    id : Int,
    nome : String,
    cpf: String,
    val profissao : String,
    val salario : BigDecimal
)
    : Pessoa (id, nome, cpf)
