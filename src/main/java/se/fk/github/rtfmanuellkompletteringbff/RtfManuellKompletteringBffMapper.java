package se.fk.github.rtfmanuellkompletteringbff;

import jakarta.enterprise.context.ApplicationScoped;
import se.fk.rimfrost.framework.regel.oul.jaxrsspec.controllers.generatedsource.model.GetUtokadUppgiftsbeskrivningResponse;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.bff.jaxrsspec.controllers.generatedsource.model.GetKompletteringResponse;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.bff.jaxrsspec.controllers.generatedsource.model.GetUppgiftsbeskrivningResponse;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.bff.jaxrsspec.controllers.generatedsource.model.PatchKompletteringRequest;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.jaxrsspec.controllers.generatedsource.model.RtfKompletteringData;

import java.util.Objects;

@ApplicationScoped
public class RtfManuellKompletteringBffMapper
{
   public GetKompletteringResponse toGetKompletteringResponse(RtfKompletteringData data)
   {
      Objects.requireNonNull(data, "Backend returned no kompletteringsdata");

      var response = new GetKompletteringResponse();
      response.setAvsikt(data.getAvsikt());
      response.setPersonnummer(data.getPersonnummer());

      return response;
   }

   public RtfKompletteringData toRtfKompletteringData(PatchKompletteringRequest request)
   {
      Objects.requireNonNull(request, "Frontend sent null patch request");

      var data = new RtfKompletteringData();
      data.setAvsikt(request.getAvsikt());
      data.setPersonnummer(request.getPersonnummer());

      return data;
   }

   public GetUppgiftsbeskrivningResponse toGetUppgiftsbeskrivningResponse(
         GetUtokadUppgiftsbeskrivningResponse utokadUppgiftsbeskrivning)
   {
      Objects.requireNonNull(utokadUppgiftsbeskrivning, "Backend returned no uppgiftsbeskrivning");

      var response = new GetUppgiftsbeskrivningResponse();
      response.setBeskrivning(utokadUppgiftsbeskrivning.getBeskrivning());

      return response;
   }
}
