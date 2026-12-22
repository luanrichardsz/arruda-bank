CREATE TABLE IF NOT EXISTS public.cliente (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(11) UNIQUE NOT NULL, 
    data_nascimento date NOT NULL,
    email VARCHAR(135) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL,
    criado_em TIMESTAMPTZ DEFAULT now()
);

CREATE TABLE IF NOT EXISTS public.conta (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    cliente_id UUID NOT NULL REFERENCES public.cliente(id) ON DELETE CASCADE,
    numero_conta INT CHECK (numero_conta BETWEEN 1111 AND 9999) UNIQUE NOT NULL,
    agencia INT CHECK (agencia BETWEEN 111 AND 999) NOT NULL,
    saldo_atual numeric(19,2) NOT NULL DEFAULT 0.00,
    limite_emprestimo numeric(19,2) NOT NULL DEFAULT 0.00,
    versao BIGINT NOT NULL DEFAULT 0,
    criado_em TIMESTAMPTZ DEFAULT now(),
    status VARCHAR(20) DEFAULT 'ATIVO'   NOT NULL CHECK (status IN ('ATIVO', 'INATIVO', 'BLOQUEADO'))
);

CREATE TABLE IF NOT EXISTS public.caixinha (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    conta_id UUID NOT NULL REFERENCES public.conta(id) ON DELETE CASCADE,
    nome VARCHAR(100) NOT NULL,
	saldo numeric(19,2) NOT NULL DEFAULT 0.00,
	meta numeric(19,2),
	criado_em TIMESTAMPTZ DEFAULT now(),
	versao BIGINT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS public.cartao (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    conta_id UUID NOT NULL REFERENCES public.conta(id) ON DELETE CASCADE,
	ultimos_quatro_digitos VARCHAR(4) NOT NULL,
	limite_total numeric(19,2) NOT NULL,
	limite_disponivel numeric(19,2) NOT NULL,
	dia_fechamento INT CHECK (dia_fechamento BETWEEN 1 AND 28) NOT NULL,
	dia_vencimento INT CHECK (dia_vencimento BETWEEN 1 AND 28) NOT NULL,
	status VARCHAR(20) DEFAULT 'ATIVO'   NOT NULL CHECK (status IN ('ATIVO', 'CANCELADO', 'LIMITE_ESGOTADO')),
    versao BIGINT NOT NULL DEFAULT 0,
	tipo VARCHAR(40) DEFAULT 'ARQUIBANCADA'   NOT NULL CHECK (tipo IN ('ARQUIBANCADA', 'SOCIAIS', 'CADEIRA_CATIVA'))
);

CREATE TABLE IF NOT EXISTS public.fatura (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    cartao_id UUID NOT NULL REFERENCES public.cartao(id) ON DELETE CASCADE,
	mes_referencia INT CHECK ( mes_referencia BETWEEN 1 AND 12) NOT NULL,
	ano_referencia INT CHECK ( ano_referencia BETWEEN 2000 AND 2100) NOT NULL,
	data_fechamento DATE,
	data_vencimento DATE,
	valor_total numeric(19,2) NOT NULL DEFAULT 0.00,
	status VARCHAR(20) DEFAULT 'ABERTA'  NOT NULL CHECK (status IN ('ABERTA', 'FECHADA', 'PAGA', 'ATRASADA'))
);

CREATE TABLE IF NOT EXISTS public.parcela_credito (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	fatura_id UUID NOT NULL REFERENCES public.fatura(id) ON DELETE CASCADE,
	descricao VARCHAR(120) NOT NULL,
	numero_parcela INT NOT NULL,
	total_parcelas INT NOT NULL,
	valor numeric(19,2) NOT NULL,
	status VARCHAR(20) DEFAULT 'PENDENTE'  NOT NULL CHECK (status IN ('PENDENTE', 'PAGA', 'ANTECIPADA')),
	data_compra TIMESTAMPTZ DEFAULT now()
);

CREATE TABLE IF NOT EXISTS public.transacao (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	tipo VARCHAR(40) NOT NULL CHECK (tipo IN ('PIX', 'DEPOSITO', 'COMPRA_CREDITO', 'RENDIMENTO_CAIXINHA', 'SAQUE' , 'ESTORNO', 'APLICACAO_CAIXINHA', 'RESGATE_CAIXINHA' , 'PAGAMENTO_FATURA' )),
	status VARCHAR(20) DEFAULT 'PENDENTE'  NOT NULL CHECK (status IN ('PENDENTE', 'PROCESSANDO', 'CONCLUIDA', 'FALHOU', 'ESTORNADA')),
	valor_total numeric(19,2) NOT NULL,
	chave_idempotencia VARCHAR(100) UNIQUE NOT NULL,
	descricao VARCHAR (120) NOT NULL,
	acontecido_em TIMESTAMPTZ DEFAULT now() NOT NULL
);

CREATE TABLE IF NOT EXISTS public.lancamento (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	transacao_id UUID NOT NULL REFERENCES public.transacao(id) ON DELETE CASCADE,
	conta_id UUID NOT NULL REFERENCES public.conta(id) ON DELETE CASCADE,
	acao VARCHAR(20) NOT NULL CHECK (acao IN ( 'DEBITO', 'CREDITO')),
	valor numeric(19,2) NOT NULL CHECK (valor > 0),
	saldo_anterior numeric(19,2) NOT NULL,
	saldo_posterior numeric(19,2) NOT NULL,
	acontecido_em TIMESTAMPTZ DEFAULT now() NOT NULL
);