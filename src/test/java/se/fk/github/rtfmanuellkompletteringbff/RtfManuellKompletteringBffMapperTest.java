package se.fk.github.rtfmanuellkompletteringbff;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.fk.rimfrost.framework.regel.oul.jaxrsspec.controllers.generatedsource.model.GetUtokadUppgiftsbeskrivningResponse;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.bff.jaxrsspec.controllers.generatedsource.model.GetKompletteringResponse;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.bff.jaxrsspec.controllers.generatedsource.model.GetUppgiftsbeskrivningResponse;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.bff.jaxrsspec.controllers.generatedsource.model.PatchKompletteringRequest;
import se.fk.rimfrost.regel.rtf.manuell.komplettering.jaxrsspec.controllers.generatedsource.model.RtfKompletteringData;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RtfManuellKompletteringBffMapperTest
{
   private final RtfManuellKompletteringBffMapper mapper = new RtfManuellKompletteringBffMapper();

   @Test
   @DisplayName("toGetKompletteringResponse mappar alla värden från RtfKompletteringData")
   void toGetKompletteringResponse_maps_all_properties()
   {
      var avsikt = UUID.randomUUID().toString();
      var personnummer = UUID.randomUUID().toString();

      GetKompletteringResponse expected = new GetKompletteringResponse();
      expected.setAvsikt(avsikt);
      expected.setPersonnummer(personnummer);

      var data = new RtfKompletteringData();
      data.setAvsikt(avsikt);
      data.setPersonnummer(personnummer);

      assertEquals(expected, mapper.toGetKompletteringResponse(data));
   }

   @Test
   @DisplayName("toGetKompletteringResponse mappar avsikt med null värde")
   void toGetKompletteringResponse_maps_null_avsikt()
   {
      String avsikt = null;
      String personnummer = UUID.randomUUID().toString();

      GetKompletteringResponse expected = new GetKompletteringResponse();
      expected.setAvsikt(avsikt);
      expected.setPersonnummer(personnummer);

      var data = new RtfKompletteringData();
      data.setAvsikt(avsikt);
      data.setPersonnummer(personnummer);

      assertEquals(expected, mapper.toGetKompletteringResponse(data));
   }

   @Test
   @DisplayName("toGetKompletteringResponse mappar personnummer med null värde")
   void toGetKompletteringResponse_maps_null_personnummer()
   {
      String avsikt = UUID.randomUUID().toString();
      String personnummer = null;

      GetKompletteringResponse expected = new GetKompletteringResponse();
      expected.setAvsikt(avsikt);
      expected.setPersonnummer(personnummer);

      var data = new RtfKompletteringData();
      data.setAvsikt(avsikt);
      data.setPersonnummer(personnummer);

      assertEquals(expected, mapper.toGetKompletteringResponse(data));
   }

   @Test
   @DisplayName("toRtfKompletteringData mappar alla värden från PatchKompletteringRequest")
   void toRtfKompletteringData_maps_all_properties()
   {
      var avsikt = UUID.randomUUID().toString();
      var personnummer = UUID.randomUUID().toString();

      var expected = new RtfKompletteringData();
      expected.setAvsikt(avsikt);
      expected.setPersonnummer(personnummer);

      var request = new PatchKompletteringRequest();
      request.setAvsikt(avsikt);
      request.setPersonnummer(personnummer);

      assertEquals(expected, mapper.toRtfKompletteringData(request));
   }

   @Test
   @DisplayName("toRtfKompletteringData mappar avsikt med null värde")
   void toRtfKompletteringData_maps_avsikt_with_null_value()
   {
      String avsikt = null;
      String personnummer = UUID.randomUUID().toString();

      var expected = new RtfKompletteringData();
      expected.setAvsikt(avsikt);
      expected.setPersonnummer(personnummer);

      var request = new PatchKompletteringRequest();
      request.setAvsikt(avsikt);
      request.setPersonnummer(personnummer);

      assertEquals(expected, mapper.toRtfKompletteringData(request));
   }

   @Test
   @DisplayName("toRtfKompletteringData mappar personnummer med null värde")
   void toRtfKompletteringData_maps_personnummer_with_null_value()
   {
      String avsikt = UUID.randomUUID().toString();
      String personnummer = null;

      var expected = new RtfKompletteringData();
      expected.setAvsikt(avsikt);
      expected.setPersonnummer(personnummer);

      var request = new PatchKompletteringRequest();
      request.setAvsikt(avsikt);
      request.setPersonnummer(personnummer);

      assertEquals(expected, mapper.toRtfKompletteringData(request));
   }

   @Test
   @DisplayName("toGetUppgiftsbeskrivningResponse mappar alla värden från GetUtokadUppgiftsbeskrivningResponse")
   void toGetUppgiftsbeskrivningResponse_maps_all_properties()
   {
      var beskrivning = UUID.randomUUID().toString();

      var expected = new GetUppgiftsbeskrivningResponse();
      expected.setBeskrivning(beskrivning);

      var response = new GetUtokadUppgiftsbeskrivningResponse();
      response.setBeskrivning(beskrivning);

      assertEquals(expected, mapper.toGetUppgiftsbeskrivningResponse(response));
   }

   @Test
   @DisplayName("toGetUppgiftsbeskrivningResponse mappar beskrivning med null värde")
   void toGetUppgiftsbeskrivningResponse_maps_beskrivning_with_null_value()
   {
      var expected = new GetUppgiftsbeskrivningResponse();
      expected.setBeskrivning(null);

      var response = new GetUtokadUppgiftsbeskrivningResponse();
      response.setBeskrivning(null);

      assertEquals(expected, mapper.toGetUppgiftsbeskrivningResponse(response));
   }
}
