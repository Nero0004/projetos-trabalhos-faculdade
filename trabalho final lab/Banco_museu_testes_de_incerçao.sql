use BDMuseuTrezeMaio;

-- Carga inicial de usuários (senha de teste '123456' armazenada em hash SHA-256)
insert into usuario (nome, email, senha, perfil, ativo)
values ("Administrador Museu", "admin@museutrezedemaio.org.br", "8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92", "ADMINISTRADOR", true),
       ("Equipe Editorial", "editor@museutrezedemaio.org.br", "8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92", "EDITOR", true),
       ("Comunidade Leitora", "leitor@museutrezedemaio.org.br", "8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92", "LEITOR", true);

-- Carga inicial de categorias
insert into categoria (nome, descricao)
values ("Exposições", "Mostras permanentes e temporárias do Museu Treze de Maio"),
       ("Eventos", "Datas comemorativas, rodas de conversa e apresentações culturais"),
       ("Acervo", "Novas aquisições, restauros e catalogação histórica"),
       ("Comunidade", "Atividades e parcerias com a comunidade negra santa-mariense"),
       ("Oficinas", "Cursos, workshops e atividades educativas");


-- Carga inicial de noticias
insert into noticia (titulo, resumo, texto, imagem_capa, situacao, destaque, data_publicacao, id_categoria, id_autor)
values ("Exposição Memórias Negras abre nova temporada",
        "Mostra reúne fotografias e documentos históricos do Clube Treze de Maio.",
        "O Museu Treze de Maio convida a comunidade e pesquisadores para a abertura da nova temporada da exposição Memórias Negras de Santa Maria.",
        "/imagens/exposicao.png",
        "PUBLICADA",
        true,
        "2026-11-20 10:00:00",
        1,
        2),
       ("Oficina de Percussão Afro-Brasileira",
        "Atividade gratuita aberta à comunidade aos sábados.",
        "Estão abertas as inscrições para a oficina de percussão e ritmos afro-brasileiros no espaço cultural do museu.",
        "/imagens/oficina.png",
        "PUBLICADA",
        false,
        "2026-11-25 14:30:00",
        5,
        2),
       ("Programação da Semana da Consciência Negra",
        "Rascunho da grade de palestras e visitas mediadas.",
        "Texto em elaboração pela equipe editorial do museu.",
        null,
        "RASCUNHO",
        false,
        null,
        2,
        2);
