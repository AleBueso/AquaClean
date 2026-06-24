package com.chatbot.chatbotempresarial;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin("*")
public class ChatController {

    @PostMapping
    public String responder(@RequestBody String mensaje) {
        mensaje = mensaje.toLowerCase();

        // IA simulada: corrige errores comunes
        mensaje = mensaje
                .replace("labado", "lavado")
                .replace("lavao", "lavado")
                .replace("premiun", "premium")
                .replace("premun", "premium")
                .replace("presio", "precio")
                .replace("orario", "horario")
                .replace("kiero", "quiero")
                .replace("qiero", "quiero")
                .replace("ajendar", "agendar")
                .replace("wasap", "whatsapp")
                .replace("watsapp", "whatsapp");

        if (mensaje.contains("hola") || mensaje.contains("buenas")) {
            return "👋 ¡Hola! Bienvenido a AquaClean Car Wash. Puedes usar los botones rápidos o escribirme tu consulta.";
        }

        if (mensaje.contains("cerrar") || mensaje.contains("cierran") || mensaje.contains("horario") || mensaje.contains("abren")) {
            return "🕒 Atendemos de lunes a sábado de 8:00 AM a 5:00 PM.";
        }

        if (mensaje.contains("moto") || mensaje.contains("motocicleta")) {
    return """
        🏍️ Sí, también lavamos motos. Tenemos estas opciones:<br><br>
        🧼 <b>Lavado básico de moto:</b> limpieza exterior general. Precio: L.80.<br>
        ✨ <b>Lavado premium de moto:</b> limpieza exterior, llantas, asiento y detalles visibles. Precio: L.130.<br>
        💎 <b>Detallado de moto:</b> limpieza profunda, plásticos, rines y acabado especial. Desde L.250.<br><br>
        Puedes escribir: <b>quiero lavar una moto</b> o usar WhatsApp para confirmar disponibilidad.
        """;
}

        if (mensaje.contains("descuento") || mensaje.contains("promo") || mensaje.contains("promocion")) {
            return "🎁 Actualmente tenemos promociones según el servicio. Puedes consultar precios o escribirnos por WhatsApp para confirmar disponibilidad.";
        }

        if (mensaje.contains("asesor") || mensaje.contains("persona") || mensaje.contains("humano")) {
            return "👤 Claro, puedes escribirnos por WhatsApp en el botón de contacto y un asesor te atenderá personalmente.";
        }

        if (mensaje.contains("sucio") || mensaje.contains("polvo") || mensaje.contains("manchado") || mensaje.contains("olor")) {
            return "✨ Por lo que describes, te recomiendo el Lavado Premium o el Detallado Completo, porque incluyen limpieza interior más profunda.";
        }

        if (mensaje.contains("rapido") || mensaje.contains("rápido") || mensaje.contains("solo por fuera")) {
            return "🚗 Te recomiendo el Lavado Básico. Es ideal si buscas algo rápido y económico.";
        }

        if (mensaje.contains("brillante") || mensaje.contains("brillo") || mensaje.contains("pintura")) {
            return "🛡️ Te recomiendo el Encerado, porque ayuda a proteger la pintura y mejora el brillo del vehículo.";
        }

        if (mensaje.contains("servicio") || mensaje.contains("servicios")) {
            return "🧼 Tenemos lavado básico, premium, aspirado interior, encerado, limpieza de motor y detallado completo.";
        }

        if (mensaje.contains("precio") || mensaje.contains("cuanto") || mensaje.contains("cuánto")) {
            return "💰 Precios: Básico L.150, Premium L.250, Aspirado L.100, Encerado L.300 y Detallado completo desde L.700.";
        }

        if (mensaje.contains("agendar") || mensaje.contains("cita") || mensaje.contains("reservar")) {
            return "📅 Puedes usar el botón Agendar para seleccionar servicio y horario disponible.";
        }

        if (mensaje.contains("ubicacion") || mensaje.contains("ubicación") || mensaje.contains("donde") || mensaje.contains("dónde")) {
            return "📍 Estamos ubicados frente a la carretera principal. Atendemos de l unes a sábado.";
        }

        if (mensaje.contains("contacto") || mensaje.contains("telefono") || mensaje.contains("teléfono") || mensaje.contains("whatsapp")) {
            return "📞 Puedes contactarnos por WhatsApp desde el botón de confirmación o al número registrado del negocio.";
        }
if (mensaje.contains("servicios adicionales") || mensaje.contains("adicionales") || mensaje.contains("extra")) {
    return """
        🧩 <b>Servicios adicionales disponibles:</b><br><br>
        🛢️ <b>Cambio de aceite y filtros:</b> servicio rápido de mantenimiento básico.<br>
        🛞 <b>Revisión rápida de neumáticos:</b> presión, limpieza de rines y abrillantado.<br>
        🌸 <b>Desodorización interior:</b> fragancias o tratamiento antibacteriano.<br>
        🪟 <b>Limpieza de vidrios y parabrisas:</b> productos antiempañantes.<br>
        🧽 <b>Lavado profundo de tapicería:</b> ideal para manchas difíciles.<br><br>
        Puedes consultar precios o solicitar uno de estos servicios al agendar.
        """;
}
        return "🤖 Puedo ayudarte con servicios, precios, horarios, ubicación, promociones, recomendaciones o agendar un lavado.";
    }
}