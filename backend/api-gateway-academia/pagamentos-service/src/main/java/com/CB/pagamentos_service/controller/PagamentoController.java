package com.CB.pagamentos_service.controller;
import org.springframework.hateoas.EntityModel;
import com.CB.pagamentos_service.dto.PagamentoDTO;
import org.springframework.hateoas.Link;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    @GetMapping
    public String teste() {
        return "PAGAMENTOS SERVICE OK";
    }

    @GetMapping("/{usuarioId}")
    public EntityModel<PagamentoDTO> verificarPagamento(
            @PathVariable Long usuarioId
    ) {
        boolean pago = usuarioId % 2 == 0;
        PagamentoDTO pagamento = new PagamentoDTO();
        pagamento.setUsuarioId(usuarioId);
        if (pago) {
            pagamento.setMensalidade("PAGA");
        } else {
            pagamento.setMensalidade("PENDENTE");
        }

        return EntityModel.of(
                pagamento,

                Link.of(
                        "http://localhost:8080/pagamentos/" + usuarioId
                ).withSelfRel(),

                Link.of(
                        "http://localhost:8080/usuarios/" + usuarioId
                ).withRel("usuario")
        );
    }
}