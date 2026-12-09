package com.ryan.todo

object Phrases {
    fun pick(list: List<String>, seed: Int): String =
        if (list.isEmpty()) "" else list[Math.abs(seed) % list.size]
    fun rand(list: List<String>): String = if (list.isEmpty()) "" else list.random()

    fun fill(s: String, n: Int? = null, data: String? = null, p: String? = null): String {
        var r = s
        if (n != null) r = r.replace("{n}", n.toString())
        if (data != null) r = r.replace("{data}", data)
        if (p != null) r = r.replace("{p}", p)
        return r
    }

    val idleEmpty = listOf(
        "Lista vazia. Pode ser paz ou pode ser esquecimento.",
        "Nada por aqui ainda. Bora inventar trabalho?",
        "Dia em branco. Escreve a primeira aí em cima.",
        "Zero tarefas. Suspeito, mas aceito.",
        "Tudo limpo. Ou você ainda não contou o que tem pra fazer.",
        "Silêncio na lista. Eu aproveito e fico quieto também.",
        "Nada na tela. Que sensação estranha de liberdade.",
        "Lista zerada. Alguém me explica como se faz isso?",
        "Nada pra fazer, ou nada anotado. Só você sabe.",
        "Começando do zero. Eu gosto de começos.",
        "Página em branco, que é onde as boas ideias moram.",
        "Ainda não tem nada. Me conta o que passa na cabeça.",
        "Tudo em ordem, por falta de ordens.",
        "Sem tarefas. Vou fingir que estou ocupado.",
        "Dia livre por enquanto. Eu confio que não dure.",
        "Vazio por aqui. Escreve uma e eu cuido do resto.",
        "Nada na lista. Se lembrar de algo, joga aqui antes que fuja.",
        "Sem pendências. Aproveita antes que alguém te mande mensagem.",
        "Quadro limpo. Parece até que você já resolveu tudo.",
        "Calmaria total. Cuidado com o que escreve aí, hein."
    )
    val emptyBig = listOf(
        "Dia livre. Escreve a primeira tarefa aí em cima.",
        "Nada por aqui. Quando a vida pedir, é só anotar.",
        "Lista vazia. Respira, ou inventa algo útil.",
        "Zero tarefas. Isso aqui nunca esteve tão organizado.",
        "Tudo em branco. Eu sou só um app esperando ser útil.",
        "Sem nada na fila. Aproveita, que isso não dura.",
        "Começo de dia sem pendência. Uma raridade.",
        "Escreve ali em cima. Eu prometo não julgar a letra.",
        "Nenhuma tarefa. Nenhum problema. Por enquanto.",
        "Aqui só tem espaço e esperança.",
        "Lista limpa. Dá até vontade de não sujar.",
        "Vazio total. Pode começar quando quiser."
    )
    val allDone = listOf(
        "Tudo certo por hoje. Descansa a cabeça.",
        "Lista de hoje zerada. Respeito.",
        "Missão cumprida. Pode fechar o computador e fingir que foi fácil.",
        "Acabou. Vai tomar um café sem culpa.",
        "Zerou o dia. Eu não consigo nem piscar de orgulho.",
        "Nada pendente. Se alguém pedir algo agora, diz que o expediente fechou.",
        "Hoje você ganhou. Amanhã a gente vê.",
        "Tudo feito. A cadeira já pode te agradecer.",
        "Dia fechado. Você é rápido, hein.",
        "Sem pendências. Que sensação estranha e boa.",
        "Lista vazia por mérito próprio. Raro de ver.",
        "Terminou tudo. Eu que não vou te dar mais trabalho.",
        "Hoje está pago. Pode sair da frente da tela.",
        "Tudo concluído. O resto do dia é bônus.",
        "Chegou no fim da lista. Poucos chegam.",
        "Ufa. Ou melhor, ufa por você, eu só fiquei olhando.",
        "Zero pendências. Hora de ser uma pessoa normal por algumas horas.",
        "Dia vencido. Eu abriria um champanhe, mas sou um app.",
        "Terminou antes do cansaço. Sinal de gênio ou de lista curta.",
        "Tudo certo por aqui. Pode relaxar o ombro."
    )
    val freeToday = listOf(
        "Hoje está livre. O resto já está anotado.",
        "Nada pra hoje. O amanhã já tem dono, e é você.",
        "Hoje sem tarefas. Os próximos dias já estão me ouvindo.",
        "Dia limpo. A fila só começa depois.",
        "Hoje é folga de lista. Pode aproveitar sem peso na consciência.",
        "Nada pra hoje, mas anotei o que vem depois. Pode confiar.",
        "Hoje respira. As outras datas ficam esperando na fila.",
        "Sem tarefas hoje. Se bater culpa, olha as seções de baixo.",
        "Hoje sem pendência. Adiantar o amanhã é opcional.",
        "Lista de hoje vazia. A de depois está bem comportada.",
        "Dia livre por aqui. O futuro já está organizado.",
        "Hoje não tem nada. É estranho, né? Aproveita.",
        "Zero pra hoje. Os outros dias estão guardados ali embaixo.",
        "Descanso oficial: nada pra hoje."
    )
    val overdueOne = listOf(
        "Tem uma atrasada. Ela não vai se resolver sozinha, já tentei esperar.",
        "Uma tarefa ficou pra trás. Vale começar por ela.",
        "Uma atrasada na lista. Ela te olha de lado desde ontem.",
        "Tem uma pendência velha ali. Bora acabar com ela antes que crie raízes.",
        "Uma atrasada. Acontece nas melhores famílias.",
        "Ficou uma de ontem. Resolve ela e o dia fica leve.",
        "Uma tarefa venceu. Sem drama, só resolver.",
        "Tem uma atrasada pedindo atenção. Educadamente, por enquanto.",
        "Uma de ontem sobrou. Começa por ela e ganha moral.",
        "A atrasada está ali. Fingir que não viu não funciona, eu testei.",
        "Tem uma tarefa com prazo vencido. Ela está ficando sem graça.",
        "Uma atrasada. Prometo não contar pra ninguém.",
        "Uma pendência antiga. Hoje é o dia dela.",
        "Sobrou uma do passado. Fecha esse capítulo primeiro."
    )
    val overdueMany = listOf(
        "Tem {n} atrasadas. Respira, uma de cada vez.",
        "{n} tarefas ficaram pra trás. Começa pela mais fácil e pega embalo.",
        "São {n} atrasadas. Não é tragédia, é só um mutirão.",
        "{n} pendências vencidas. Hoje é dia de passar a limpo.",
        "Tem {n} que deveriam ter saído ontem. Bora recuperar.",
        "{n} atrasadas na lista. Ninguém precisa saber, resolve logo.",
        "A fila de atrasadas tem {n}. Escolhe uma e começa.",
        "{n} tarefas esperando desde antes. Elas já estão íntimas de você.",
        "São {n} atrasadas. Vamos tratar isso com carinho e velocidade.",
        "{n} vencidas. Pense nelas como dívidas pequenas e quitáveis.",
        "Tem {n} acumuladas. Uma por uma, e o monte desaparece.",
        "{n} atrasadas. Faz a primeira e vê o resto encolher.",
        "Atrasaram {n}. Dia de ser o herói da própria agenda.",
        "{n} pendências antigas. Hoje é dia de faxina."
    )
    val p1Today = listOf(
        "Tem uma p1 na lista. Começa por ela e o resto fica fácil.",
        "Uma p1 te espera. É a que realmente importa hoje.",
        "Atenção: p1 na área. Resolve antes que ela crie ciúmes das outras.",
        "Tem prioridade máxima por aqui. Começa por ela.",
        "A p1 está de olho em você. Educadamente, mas está.",
        "Uma p1 hoje. As outras podem esperar um pouquinho.",
        "Primeiro a p1, depois o mundo.",
        "Tem p1. Se tudo é urgente, ela é a mais.",
        "Uma p1 na lista. Café, foco e vai.",
        "Hoje tem p1. Respira fundo e ataca antes do almoço.",
        "A p1 é a chefe da lista. Atende ela primeiro.",
        "Tem tarefa p1. Ela não aceita ficar pra depois.",
        "Uma p1 pendente. O resto fica mais leve quando ela sair.",
        "Prioridade máxima à vista. Resolve ela e o dia é seu."
    )
    val one = listOf(
        "Só uma coisa hoje. Dá pra resolver rápido.",
        "Uma tarefa só. Isso é praticamente um feriado.",
        "Falta uma. Você consegue, e eu confio.",
        "Uma na lista. Eu diria que está fácil, mas não quero te distrair.",
        "Só uma. Se fizer agora, o dia vira bônus.",
        "Uma única pendência. Boa sorte, ou melhor, boa execução.",
        "Resta uma. O fim está próximo, e é um bom fim.",
        "Uma tarefa e acabou. Vai lá, eu seguro o resto.",
        "Hoje é uma só. Raridade de se ver.",
        "Uma coisa pra fazer. Parece até que você planejou.",
        "Só uma. Dá pra fazer olhando o celular de canto de olho.",
        "Uma tarefa. O universo está sendo gentil hoje.",
        "Falta só uma. Quase na linha de chegada.",
        "Uma pendência e fim. Eu daria tchau pro resto do dia."
    )
    val few = listOf(
        "São {n} coisas. Dá pra fechar com calma.",
        "{n} tarefas hoje. Isso é tranquilo, só não se distrai.",
        "Tem {n} na lista. Dá pra resolver antes do café esfriar.",
        "{n} coisas pra fazer. Nada que um bom foco não resolva.",
        "São {n}. Eu diria que está leve, mas não quero te dar moleza.",
        "{n} pendências. Um dia comum, sem drama.",
        "Hoje são {n}. Dá pra fazer e ainda sobrar tempo pra reclamar do trânsito.",
        "{n} tarefas na fila. Cada uma é pequena, o conjunto é que assusta.",
        "Tem {n} coisas. Começa por qualquer uma, só começa.",
        "{n} na lista. Se o dia colaborar, a gente fecha cedo.",
        "São {n} coisas. Dá pra respirar e resolver.",
        "Só {n} hoje. Já vi dias piores, e você também.",
        "{n} tarefas. Vamos fingir que é fácil e ver o que acontece.",
        "Tem {n} esperando. Elas são educadas, mas não infinitas."
    )
    val some = listOf(
        "São {n} tarefas. Um dia cheio, mas nada impossível.",
        "{n} coisas hoje. Hora de escolher por onde começar.",
        "Tem {n} na lista. Vale pegar a mais chata primeiro.",
        "{n} pendências. Respira e vai por partes.",
        "Dia movimentado: {n} tarefas. Sem pânico, com café.",
        "{n} coisas. Não precisa ser herói, só constante.",
        "São {n}. Se cada uma levar 20 minutos, a conta fecha.",
        "{n} na fila. Um passo de cada vez e o dia passa.",
        "Tem {n}. Dá pra fazer, só não dá pra enrolar.",
        "{n} tarefas. Eu apostaria em você, se apostar fosse coisa minha.",
        "São {n} na lista. A primeira é a mais difícil de começar.",
        "{n} coisas pra fazer. Escolhe uma e deixa o resto sofrer calado.",
        "Dia com {n} tarefas. Pega uma, tira ela da frente.",
        "{n} pendências. É muita coisa, mas é só coisa."
    )
    val many = listOf(
        "São {n} tarefas. Respira, vai uma de cada vez.",
        "{n} na lista. Eu também fiquei nervoso, mas passou.",
        "Hoje tem {n}. Prioriza, e deixa o resto aprender a esperar.",
        "{n} pendências. Se der pra riscar duas antes do almoço, já é vitória.",
        "Dia pesado: {n} tarefas. Eu acredito em você, e em café.",
        "{n} coisas. Talvez seja hora de empurrar algumas pra amanhã.",
        "Tem {n} na fila. Vale decidir o que realmente precisa ser hoje.",
        "São {n}. Começa pela mais curta e ganha ritmo.",
        "{n} tarefas. Se tudo é prioridade, nada é. Marca um p1 aí.",
        "A lista está cheia: {n}. Nem toda tarefa precisa ser hoje, só a de verdade.",
        "{n} pendências. Respira fundo e escolhe a primeira.",
        "Hoje o dia tem {n} tarefas. Eu ficaria com sono só de ler.",
        "{n} na lista. Divide e conquista, como diz o ditado.",
        "São {n} coisas. Uma por vez, e você chega lá."
    )
    val morning = listOf(
        "Bom dia. Café primeiro, depois as {n} tarefas.",
        "Bom dia. Hoje tem {n} na lista, e o dia está só começando.",
        "Bom dia. Antes de tudo, água. Depois, a lista.",
        "Manhã boa pra resolver coisa difícil. Tem {n} esperando.",
        "Bom dia. Eu já acordei com {n} tarefas na cabeça, pensando em você.",
        "Cedo ainda. Dá pra adiantar bastante das {n}.",
        "Bom dia. O foco é mais barato de manhã, aproveita.",
        "Manhã. Resolve a mais chata antes que o dia fique barulhento.",
        "Bom dia. Tem {n} esperando, mas elas não mordem.",
        "Bom dia. Se começar agora, almoça sem culpa.",
        "Manhã de {n} tarefas. Eu daria play num som e começaria.",
        "Bom dia. Primeiro a mais difícil, depois o resto vira passeio."
    )
    val lunch = listOf(
        "Quase hora do almoço. Tem {n} na lista, mas comida é prioridade.",
        "Meio-dia. Resolve uma e vai almoçar com a consciência leve.",
        "Hora de comer. As {n} tarefas esperam, são pacientes.",
        "Almoço chegando. Eu diria pra riscar uma antes de levantar.",
        "Fome e foco não combinam. Almoça e volta pras {n}.",
        "Meio do dia. Já deu pra adiantar bastante, ou ainda não?",
        "Hora do almoço. Eu não como, mas respeito quem come.",
        "Tem {n} na lista. Depois do almoço tudo rende mais, quase mágico.",
        "Pausa pro almoço. A lista guarda seu lugar.",
        "Hora de abastecer. Depois a gente volta pras {n}."
    )
    val afternoon = listOf(
        "Boa tarde. Ainda tem {n} na lista, dá pra fechar antes de sair.",
        "Tarde. O sono bate, mas as {n} tarefas não ligam.",
        "Boa tarde. Um café agora e você risca mais duas.",
        "Tarde de foco. Tem {n} esperando por você.",
        "Boa tarde. O dia ainda tem fôlego pras {n} pendências.",
        "Tarde. A energia cai, mas a lista não.",
        "Boa tarde. Vai riscando, que o fim do expediente se aproxima.",
        "Tarde longa pela frente. {n} tarefas, e você aguenta.",
        "Boa tarde. Se fizer uma agora, o resto do dia fica leve.",
        "Tarde. Eu sei que o sofá chama, mas as {n} chamam mais alto.",
        "Boa tarde. Falta pouco pra terminar o dia, mas não pras {n}.",
        "Tarde. Hora de atacar o que sobrou."
    )
    val evening = listOf(
        "Boa noite. Ainda tem {n} na lista. Eu não ia te cobrar, mas a lista cobra.",
        "Noite. Dá pra resolver rapidinho e ir descansar.",
        "Boa noite. As {n} pendências sabem esperar, mas não pra sempre.",
        "Noite chegando. Vale fechar o que dá e deixar o resto pra amanhã.",
        "Boa noite. Já fez bastante hoje, falta só o restinho.",
        "Hora tardia pra tantas tarefas. Prioriza o que importa.",
        "Noite. O dia foi longo, mas ainda tem {n} na fila.",
        "Boa noite. Se riscar uma, dorme melhor.",
        "Noite de resolver pendência. Depois é cama e paz.",
        "Boa noite. As {n} podem esperar amanhã, se você deixar.",
        "Noite. Respira, termina o que for rápido, e descansa.",
        "Boa noite. A lista não dorme, mas você devia."
    )
    val lateNight = listOf(
        "Ainda acordado? As {n} tarefas aprovam, eu nem tanto.",
        "Madrugada. Esse trabalho poderia esperar o sol, sabia?",
        "Hora de dormir, não de riscar tarefa. Mas se for rápido, vai.",
        "Madrugada produtiva. Eu respeito, mas me preocupo.",
        "A essa hora só o app e você estão acordados. Tem {n} na lista.",
        "Dormir é uma tarefa também. Está na lista?",
        "Hora estranha pra trabalhar. Tem {n} tarefas e muito sono.",
        "Madrugada. Resolve só o essencial e vai pra cama.",
        "Eu não durmo, mas você devia. As {n} esperam.",
        "Noite alta. Nenhuma tarefa vale mais que o seu descanso.",
        "Ainda de pé. A lista agradece, o travesseiro reclama.",
        "Madrugada. Qualquer decisão agora vale menos que um bom sono."
    )
    val monday = listOf(
        "Segunda-feira. Tem {n} na lista e uma semana inteira pela frente.",
        "Segunda. O começo é sempre o pior, depois acostuma.",
        "Começo de semana com {n} tarefas. Respira e vai.",
        "Segunda-feira, a prova de fogo. Tem {n} esperando.",
        "Semana nova. Lista com {n}. Tudo bem, a gente dá conta.",
        "Segunda. Se começar bem, a semana ajuda.",
        "Dia de recomeçar. {n} tarefas na fila e muito café pela frente.",
        "Segunda-feira cheia: {n}. Mas ainda é só segunda.",
        "A semana começou, e a lista também. São {n}.",
        "Segunda. Café forte e {n} tarefas, é o combo clássico."
    )
    val friday = listOf(
        "Sexta. Tem {n} na lista, mas o fim de semana está logo ali.",
        "Sexta-feira. Resolve as {n} e libera a cabeça.",
        "Quase fim de semana. Falta só riscar as {n}.",
        "Sexta. O corpo já está no sábado, mas a lista ainda não.",
        "Sexta-feira com {n} tarefas. Dá pra fechar cedo, se o foco permitir.",
        "Último dia útil. Termina as {n} e vai viver.",
        "Sexta. Quanto mais cedo terminar, mais cedo o fim de semana começa.",
        "Dia de fechar a semana. Tem {n} esperando.",
        "Sexta. Faz o essencial e deixa o resto pra segunda, ela não liga.",
        "Sextou, mas ainda tem {n} na lista. Bora resolver."
    )
    val weekend = listOf(
        "Fim de semana, e ainda tem {n} na lista. Dedicação ou azar?",
        "Sábado ou domingo e você aqui. Eu respeito, mas descansa também.",
        "Tem {n} tarefas no fim de semana. Faz o que for rápido e descansa.",
        "Fim de semana. As tarefas podem esperar, mas você escolhe.",
        "Hora de descanso. Se der, risca uma e relaxa.",
        "Fim de semana produtivo. Só não esquece de viver.",
        "Tem {n} na lista. Faz com calma, ninguém está correndo hoje.",
        "Dia de folga com {n} tarefas. Foco leve e muito sofá.",
        "Fim de semana. Se alguém te cobrar, aponta pra mim.",
        "Hoje é dia de descanso, mas {n} tarefas sabem onde você mora."
    )
    // MARK: - Reações (acontecem na hora, e somem sozinhas)

    val addPlain = listOf(
        "Anotado.", "Anotei. Pode confiar.", "Na lista.", "Guardei aqui. Não vai fugir.",
        "Feito, está anotada.", "Anotada. Agora é só não esquecer de fazer.", "Entrou na fila.",
        "Coloquei na lista. Ela vai ficar esperando, bem-comportada.",
        "Anotado, e prometo não esquecer, ao contrário de você.", "Pronto, tá lá.",
        "Mais uma na lista. A coleção cresce.", "Registrei. Agora é com você.",
        "Tá na lista. Pode tirar da cabeça.", "Adicionada. Já pode esquecer, que eu lembro.",
        "Anotei. Se precisar de um empurrão, me avisa.", "Na fila, junto com as outras."
    )
    val addToday = listOf(
        "Anotado pra hoje. Corajoso.", "Hoje, então. Eu gosto da ambição.",
        "Pra hoje mesmo. Anotei, agora é correr.", "Entrou no dia de hoje. Boa sorte.",
        "Hoje, sem enrolar. Anotado.", "Pra hoje. Bora, então.",
        "Anotado pra hoje, e eu fico de olho.", "Na lista de hoje. O relógio já está contando.",
        "Hoje. Gostei da decisão, vamos ver a execução.", "Pra hoje. Eu não julgo, só conto.",
        "Colocada pra hoje. Quem não arrisca não petisca.", "Hoje mesmo. Eu acredito."
    )
    val addTomorrow = listOf(
        "Anotado pra amanhã. Seu eu de amanhã que se vire.", "Amanhã, então. Deixei guardado.",
        "Pra amanhã. A procrastinação organizada é a melhor.", "Amanhã. Eu lembro, você relaxa.",
        "Pra amanhã, anotei. Pode dormir tranquilo.", "Amanhã é um bom dia pra isso. Anotado.",
        "Deixei pra amanhã. Passa por aqui antes de esquecer.",
        "Amanhã. Vai ser problema do seu eu futuro.", "Pra amanhã, feito. Hoje está limpo.",
        "Amanhã entra na agenda. Hoje está livre dessa.", "Anotei pra amanhã. A gente se vê lá.",
        "Amanhã, combinado."
    )
    val addLater = listOf(
        "Anotado pra {data}. Está longe, mas eu aviso quando chegar.", "{data}, então. Já está guardada.",
        "Pra {data}. Planejamento é uma beleza.", "Deixei marcada pra {data}. Pode esquecer, eu não.",
        "Pra {data}, anotei. Que organização, hein.", "{data} na agenda. Você do futuro agradece.",
        "Marcada pra {data}. Até lá, ela fica quietinha.", "Pra {data}. Eu cuido dela até lá.",
        "Anotada pra {data}. A calma é uma virtude.", "{data}, combinado. Vai ser tranquilo, ou não.",
        "Está tudo certo pra {data}. Já vai ficar na seção certa.", "Pra {data}. Tem tempo, mas não demais."
    )
    val addP1 = listOf(
        "Anotei como p1. Essa é das importantes.", "P1 registrada. Já nasce com pressa.",
        "Prioridade máxima, anotado. Vai pro topo.", "Uma p1 nova. Vou tratar com respeito.",
        "Na lista, com p1. Ela vai furar a fila.", "P1 na área. Eu já separei um cantinho de honra.",
        "Anotada, e é p1. Sem enrolação.", "Entrou como p1. O resto que espere.",
        "Prioridade alta anotada. Bora.", "Uma p1 nova. A lista agradece a clareza."
    )
    val addP1Dated = listOf(
        "Anotei como p1 pra {data}. Importante e com prazo, que combo.", "P1 pra {data}. Vou ficar de olho no calendário.",
        "Prioridade máxima pra {data}. Sem desculpas.", "P1, {data}. Eu vou lembrando.",
        "Uma p1 marcada pra {data}. Vamos com calma, mas com foco.", "P1 pra {data}. Já está no topo da lista do dia.",
        "Anotada pra {data}, e é p1. Sem sustos.", "P1 com data pra {data}. Planejamento nível chefe."
    )
    val addP2 = listOf(
        "Anotei como p2. Importante, sem drama.", "P2 registrada. Nem urgente nem esquecível.",
        "Na lista, como p2. Fica no meio-termo.", "Uma p2. Dá pra respirar.",
        "P2 anotada. Boa pro meio do dia.", "Entrou como p2. Sem pressa, mas sem sumir.",
        "P2 na lista. Equilíbrio é tudo.", "Anotada com p2. A prioridade do meio, a mais honesta."
    )
    val addP3 = listOf(
        "Anotei como p3. Sem pressa.", "P3 registrada. Quando der, a gente vê.",
        "Na lista, como p3. Ela espera sentada.", "Uma p3. Pode ficar pro fim.",
        "P3 anotada. Deixa as importantes irem primeiro.", "Entrou como p3. Tranquila, como deve ser.",
        "P3 na fila. Se sobrar tempo, ótimo.", "Anotada com p3. Ela entende a posição dela."
    )
    val addPSuffix = listOf(
        "E com {p}, como pediu.", "Marcada como {p}.", "Prioridade {p} registrada.",
        "Já com {p} no pacote.", "Com {p}, tudo certo.", "E {p} anotada também."
    )
    val complete = listOf(
        "Mais uma fechada.", "Boa, essa saiu da lista.", "Feito. Próxima.", "Isso. Uma a menos.",
        "Riscada. Eu adoro esse som.", "Uma pendência a menos no mundo.",
        "Menos uma pra atrapalhar o sono.", "Essa foi. A lista agradece.",
        "Concluída. Pode se sentir produtivo.", "Fechada com classe.",
        "Tchau, tarefa. Foi bom enquanto durou.", "Essa já era. Vamos pra próxima?",
        "Menos uma, mais leve a cabeça.", "Resolvida. Você é rápido assim com tudo?",
        "Marcada como feita. Eu nem vi acontecer.", "Pronto. A lista ficou mais magra."
    )
    val completeP1 = listOf(
        "A p1 caiu. O resto agora é moleza.", "Riscou a p1. Isso é que é começar certo.",
        "P1 resolvida. O dia ficou mais leve.", "Fechou a p1. As outras sabem quem manda.",
        "A mais importante foi. Pode relaxar um pouco.", "P1 concluída. Merece um café.",
        "Acabou com a p1. Eu aplaudo, em silêncio.", "A p1 saiu da lista. O dia agora é seu.",
        "Resolveu a chefe da lista. Respeito.", "P1 riscada. O resto ficou até com medo."
    )
    val completeLast = listOf(
        "Última da lista. Dia fechado.", "Era a última. Acabou o expediente, por conta do app.",
        "Lista zerada. Hoje você é imbatível.", "A última caiu. Vai viver a vida.",
        "Tudo concluído. Eu até sinto orgulho.", "Fim da lista. Dá pra ouvir o silêncio de uma mente leve.",
        "Zerou. Pode fechar o app e me deixar sozinho.", "Terminou tudo. Eu queria ter uma medalha pra te dar.",
        "Última riscada. O dia é seu.", "Nada mais pendente. Que sensação boa, né?",
        "Acabou. Hoje você mereceu um descanso de verdade.", "Lista vazia por mérito próprio. Anota aí: você é bom."
    )
    val milestones: Map<Int, List<String>> = mapOf(
        3 to listOf("Três hoje. Pegou o ritmo.", "Já são três. Aquecimento concluído.", "Três concluídas. Eu estou impressionado, mais ou menos."),
        5 to listOf("Cinco hoje. Isso é produtividade de verdade.", "Já são cinco. Eu perdi a conta de quantas vezes torci.", "Cinco concluídas. Quem te viu, quem te vê."),
        7 to listOf("Sete concluídas. Você está em modo máquina.", "Sete hoje. Alguém chama o RH, isso é demais.", "Já são sete. A lista está com medo."),
        10 to listOf("Dez concluídas. Isso já é esporte.", "Dez hoje. Eu preciso sentar um pouco.", "Dez tarefas. Hoje você é lenda.")
    )
    val removed = listOf(
        "Sumiu da lista. Sem julgamentos.", "Excluída. Essa nunca existiu.", "Apagada. Menos uma pra se preocupar.",
        "Removida. Ela não vai fazer falta.", "Pronto, desistiu dela. Faz parte.",
        "Tirei da lista. Às vezes soltar é a melhor opção.", "Excluída. Vou fingir que não vi.",
        "Foi embora. Nem tchau disse.", "Apagada. Acontece com as melhores intenções.", "Removida da lista. Que alívio, né?"
    )
    val dateChanged = listOf(
        "Data ajustada pra {data}. Sem problema, planos mudam.", "Agora é {data}. Anotei.",
        "Passou pra {data}. Cuidado pra não virar hábito.", "Movida pra {data}. Eu não vi nada.",
        "{data}, então. Boa escolha.", "Nova data: {data}. Atualizei aqui.",
        "Mudou pra {data}. A lista se adapta.", "Tudo certo, agora é {data}.",
        "{data} agora. Eu aceito qualquer data, sou flexível.", "Remarcada pra {data}. Ela entendeu."
    )
    val dateCleared = listOf(
        "Tirei a data. Agora é pra quando der.", "Sem data. Livre, leve e solta.",
        "Data removida. Hoje é o dia dela, então.", "Sem prazo. Perigoso, mas liberdade é liberdade.",
        "Data apagada. Ela agora vive sem pressão.", "Sem data de novo. Você é uma pessoa de coragem."
    )
    val prioChanged = listOf(
        "Agora é {p}. Ajustei.", "Prioridade {p}. Anotei a mudança.", "Mudou pra {p}. Tudo certo.",
        "{p} agora. A lista se reorganiza sozinha.", "Atualizei pra {p}. Fácil, né?",
        "{p}, então. Reorganizei.", "Prioridade nova: {p}. Subiu ou desceu, mas anotei.", "Agora vale como {p}."
    )
    val prioCleared = listOf(
        "Tirei a prioridade. Ela agora é livre.", "Sem prioridade. Pode ficar por último.",
        "Prioridade removida. Vai viver em paz.", "Sem prioridade nenhuma. A tarefa respira aliviada.",
        "Prioridade apagada. Uma a menos pra se estressar.", "Zerei a prioridade. Ela volta pra fila normal."
    )
    val undone = listOf(
        "Desfeito. Como se nada tivesse acontecido.", "Voltei no tempo. Sem paradoxos.",
        "Desfiz. Todo mundo merece uma segunda chance.", "Ctrl+Z aplicado. Eu não vi nada.",
        "Voltou pra lista. Ela estava com saudade.", "Desfeito. Isso aqui é uma máquina do tempo, na verdade.",
        "Pronto, voltei atrás. Pode errar de novo, eu gosto.", "Desfeito. Fica entre nós.",
        "Voltou como estava. Mudar de ideia é saudável.", "Desfazer feito. A lista agradece a indecisão."
    )
    val redone = listOf(
        "Refeito. Tinha certeza, então.", "Fiz de novo. Agora vai.", "Refeito. A decisão final, espero.",
        "De volta ao que era. Vai e vem organizado.", "Refeito. Eu só obedeço.",
        "Aplicado de novo. Consistência é uma virtude."
    )
    val nothingToUndo = listOf(
        "Nada pra desfazer. Você ainda não fez besteira.", "Sem nada pra voltar. Histórico limpo.",
        "Não tem o que desfazer. Eu juro que olhei.", "Nada a desfazer. Que vida tranquila.",
        "Histórico vazio. Hoje você ainda não errou."
    )
    val nothingToRedo = listOf(
        "Nada pra refazer. Você não desfez nada.", "Sem nada pra refazer. Seguimos em frente.",
        "Nada na fila de refazer. Tudo em dia.", "Refazer o quê? Eu não vi nada ser desfeito."
    )
    // MARK: - Pequenos textos fixos na tela

    val counterZero = listOf("tudo em dia", "zerado", "nada pendente", "limpo", "em paz", "tudo riscado")
    val counterOne = listOf("falta uma", "só uma", "uma na fila", "resta uma", "quase lá", "uma pendente")
    val counterMany = listOf("faltam {n}", "{n} na fila", "{n} pra hoje", "{n} pendentes", "{n} esperando", "{n} na lista")
    val placeholderEmpty = listOf(
        "O que vem hoje?", "Anota aí, eu entendo amanhã e p1", "Escreve a primeira, eu cuido do resto",
        "Qual é o plano?", "Tem algo na cabeça? Joga aqui", "Fala comigo: o que precisa ser feito?",
        "Ex: ligar pro cliente amanhã p1", "Digita uma tarefa, eu sou todo ouvidos",
        "O que não pode ser esquecido hoje?", "Pode escrever, eu não me assusto fácil",
        "Tarefa nova, vida nova", "Que tal começar por algo pequeno?",
        "Ex: enviar proposta semana que vem", "Anota antes que esqueça"
    )
    val placeholderBusy = listOf(
        "Mais alguma coisa?", "Ex: enviar proposta amanhã p1", "Algo para a semana que vem?",
        "Lembrou de mais uma?", "Pode botar mais, eu aguento", "Tem espaço pra mais uma",
        "Escreve aí, eu entendo p1, p2 e p3", "Mais uma pra lista?", "Digite e dê enter, o resto é comigo",
        "Algo pra amanhã?", "Ex: pagar boleto hoje p2", "Já pensou em tudo? Eu deixo anotar mais",
        "Joga mais uma na fila", "Qualquer coisa, eu anoto", "Diz segunda que vem e eu entendo",
        "Fala hoje, amanhã ou p1 e eu me viro"
    )
    val sectionTomorrow = listOf(
        "Amanhã · já anotado", "Amanhã · pode esperar", "Amanhã · seu eu de amanhã resolve",
        "Amanhã · fila de espera", "Amanhã · guardado aqui", "Amanhã · sem pressa por enquanto",
        "Amanhã · fica pra depois", "Amanhã · já está na agenda"
    )
    val sectionLater = listOf(
        "{data} · já está na lista", "{data} · ainda tem tempo", "{data} · guardado com carinho",
        "{data} · bem longe, bem seguro", "{data} · fila do futuro", "{data} · pode esquecer, eu lembro",
        "{data} · um problema de cada vez", "{data} · calma, ainda não é hoje",
        "{data} · aguardando sua vez", "{data} · anotado e comportado"
    )
    val noToday = listOf(
        "Nada para hoje. Aproveita o respiro.", "Hoje está livre. Faz algo inútil e bom.",
        "Sem tarefas hoje. Fingir que está ocupado também vale.", "Nada pra hoje. O sofá agradece.",
        "Hoje sem pendência. Eu até estranho.", "Dia vago. Use com sabedoria, ou não.",
        "Nada na lista de hoje. Eu estou de boa.", "Hoje é dia de respirar. As outras datas esperam.",
        "Lista de hoje vazia. A de baixo está em ordem.", "Zero pra hoje. Um luxo.",
        "Nada marcado. Que tal um café sem culpa?", "Hoje está tranquilo. Pode ir devagar."
    )
    val doneSub = listOf(
        "Eu, no seu lugar, tomava um café.", "A lista agradece, e eu também.",
        "Pode fechar o app. Sério, eu vou ficar bem.", "Se alguém pedir mais algo, o expediente acabou.",
        "Isso merece pelo menos um suspiro de alívio.", "Dia ganho. O resto é lucro.",
        "Hoje você foi rápido, e eu fiquei só olhando.", "Se quiser, adianta o de amanhã. Mas ninguém precisa saber.",
        "Eu daria um troféu, mas sou só pixels.", "Pausa merecida. Eu seguro as pontas.",
        "A produtividade de hoje foi lendária.", "Pode relaxar. A cadeira merece."
    )
    val prioHint1 = listOf("começa por essa", "a chefe da lista", "antes de tudo", "sem enrolar", "urgente de verdade", "vai pro topo")
    val prioHint2 = listOf("ainda hoje", "no meio-termo", "importante, sem drama", "com calma", "depois da p1", "equilibrada")
    val prioHint3 = listOf("quando der", "sem pressa", "pode esperar", "se sobrar tempo", "a última da fila", "tranquila")
    fun added(label: String?, priority: Int?): String {
        if (priority == 1) {
            if (label != null) return fill(rand(addP1Dated), data = label.lowercase())
            return rand(addP1)
        }
        var text: String
        if (label != null) {
            text = when (label) {
                "Hoje" -> rand(addToday)
                "Amanhã" -> rand(addTomorrow)
                else -> fill(rand(addLater), data = label.lowercase())
            }
            if (priority != null) text += " " + fill(rand(addPSuffix), p = "p$priority")
        } else if (priority != null) {
            text = rand(if (priority == 2) addP2 else addP3)
        } else {
            text = rand(addPlain)
        }
        return text
    }

    fun completed(doneToday: Int, last: Boolean, priority: Int?): String {
        if (last) return rand(completeLast)
        milestones[doneToday]?.let { return rand(it) }
        if (priority == 1) return rand(completeP1)
        return rand(complete)
    }
}
