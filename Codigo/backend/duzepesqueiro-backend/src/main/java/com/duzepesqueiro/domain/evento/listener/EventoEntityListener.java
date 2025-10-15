package com.duzepesqueiro.domain.evento.listener;

import com.duzepesqueiro.application.config.SpringContext;
import com.duzepesqueiro.domain.evento.model.EventoModel;
import com.duzepesqueiro.domain.evento.model.LogAlteracaoEvento;
import com.duzepesqueiro.domain.evento.model.StatusEvento;
import com.duzepesqueiro.domain.evento.repository.LogAlteracaoEventoRepository;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PreUpdate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

public class EventoEntityListener {

    @PostLoad
    public void afterLoad(EventoModel e) {
        // Tira "fotografia" do estado atual para comparação futura
        e.set_prevNome(e.getNome());
        e.set_prevStatus(e.getStatus());
        e.set_prevDataHoraInicio(e.getDataHoraInicio());
        e.set_prevDataHoraFim(e.getDataHoraFim());
        e.set_prevCategoria(e.getCategoria());
        e.set_prevLocal(e.getLocal());
        e.set_prevPrecoInscricao(e.getPrecoInscricao() != null ? e.getPrecoInscricao().toPlainString() : null);
        e.set_prevImagemUrl(e.getImagemUrl());
        e.set_prevOrganizador(e.getOrganizador());
        e.set_prevCapacidade(e.getCapacidade());
        e.set_prevDescricao(e.getDescricao());
    }

    @PreUpdate
    public void beforeUpdate(EventoModel e) {
        List<String> descricoes = new ArrayList<>();

        // Comparações campo a campo (adapte conforme necessário)
        if (diff(e.get_prevNome(), e.getNome())) {
            descricoes.add(String.format("Nome alterado de '%s' para '%s'", safe(e.get_prevNome()), safe(e.getNome())));
        }
        if (diffEnum(e.get_prevStatus(), e.getStatus())) {
            descricoes.add(String.format("Status alterado de %s para %s",
                    enumSafe(e.get_prevStatus()), enumSafe(e.getStatus())));
        }
        if (diffTime(e.get_prevDataHoraInicio(), e.getDataHoraInicio())) {
            descricoes.add(String.format("Data/hora de início alterada de %s para %s",
                    timeSafe(e.get_prevDataHoraInicio()), timeSafe(e.getDataHoraInicio())));
        }
        if (diffTime(e.get_prevDataHoraFim(), e.getDataHoraFim())) {
            descricoes.add(String.format("Data/hora de fim alterada de %s para %s",
                    timeSafe(e.get_prevDataHoraFim()), timeSafe(e.getDataHoraFim())));
        }
        if (diff(e.get_prevCategoria(), e.getCategoria())) {
            descricoes.add(String.format("Categoria alterada de '%s' para '%s'", safe(e.get_prevCategoria()),
                    safe(e.getCategoria())));
        }
        if (diff(e.get_prevLocal(), e.getLocal())) {
            descricoes.add(
                    String.format("Local alterado de '%s' para '%s'", safe(e.get_prevLocal()), safe(e.getLocal())));
        }
        if (diff(e.get_prevPrecoInscricao(),
                e.getPrecoInscricao() != null ? e.getPrecoInscricao().toPlainString() : null)) {
            descricoes.add(String.format("Preço de inscrição alterado de %s para %s",
                    safe(e.get_prevPrecoInscricao()),
                    e.getPrecoInscricao() != null ? e.getPrecoInscricao().toPlainString() : "null"));
        }
        if (diff(e.get_prevImagemUrl(), e.getImagemUrl())) {
            descricoes.add(String.format("Imagem URL alterada de '%s' para '%s'", safe(e.get_prevImagemUrl()),
                    safe(e.getImagemUrl())));
        }
        if (diff(e.get_prevOrganizador(), e.getOrganizador())) {
            descricoes.add(String.format("Organizador alterado de '%s' para '%s'", safe(e.get_prevOrganizador()),
                    safe(e.getOrganizador())));
        }
        if (diffInt(e.get_prevCapacidade(), e.getCapacidade())) {
            descricoes.add(String.format("Capacidade alterada de %s para %s",
                    intSafe(e.get_prevCapacidade()), intSafe(e.getCapacidade())));
        }
        if (diff(e.get_prevDescricao(), e.getDescricao())) {
            descricoes.add("Descrição alterada");
        }

        if (descricoes.isEmpty())
            return;

        String user = resolveUsuarioLogado();
        LogAlteracaoEventoRepository repo = SpringContext.getBean(LogAlteracaoEventoRepository.class);

        ZonedDateTime agora = ZonedDateTime.now();
        for (String d : descricoes) {
            LogAlteracaoEvento log = new LogAlteracaoEvento(e, user, agora, d);
            repo.save(log);
        }

        // Atualiza snapshots para próximas alterações
        afterLoad(e);
    }

    private String resolveUsuarioLogado() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated()) {
                return auth.getName();
            }
        } catch (Exception ignored) {
        }
        return "sistema";
    }

    private static boolean diff(String oldV, String newV) {
        if (oldV == null && newV == null)
            return false;
        if (oldV == null || newV == null)
            return true;
        return !oldV.equals(newV);
    }

    private static boolean diffEnum(StatusEvento oldV, StatusEvento newV) {
        return oldV != newV;
    }

    private static boolean diffTime(java.time.ZonedDateTime oldV, java.time.ZonedDateTime newV) {
        if (oldV == null && newV == null)
            return false;
        if (oldV == null || newV == null)
            return true;
        return !oldV.isEqual(newV);
    }

    private static boolean diffInt(Integer oldV, Integer newV) {
        if (oldV == null && newV == null)
            return false;
        if (oldV == null || newV == null)
            return true;
        return !oldV.equals(newV);
    }

    private static String safe(String s) {
        return s == null ? "null" : s;
    }

    private static String enumSafe(StatusEvento e) {
        return e == null ? "null" : e.name();
    }

    private static String timeSafe(ZonedDateTime z) {
        return z == null ? "null" : z.toString();
    }

    private static String intSafe(Integer i) {
        return i == null ? "null" : i.toString();
    }
}
