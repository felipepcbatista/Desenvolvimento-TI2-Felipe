import { useCallback, useEffect, useState } from "react";
import useEmblaCarousel from "embla-carousel-react";
import Autoplay from "embla-carousel-autoplay";
import { ChevronLeft, ChevronRight } from "lucide-react";
import { EventCard } from "./EventCard";
import { Button } from "@/components/ui/button";
import { cn } from "@/lib/utils";

// Import event images
import evento1 from "@/assets/evento1.jpg";
import evento2 from "@/assets/evento2.jpg";
import evento3 from "@/assets/evento3.jpg";
import evento4 from "@/assets/evento4.jpg";

export const events = [
{
  id: 1,
  title: "Torneio de Pesca Esportiva BH 2025",
  date: "March 15, 2025",
  time: "7:00 AM - 5:00 PM",
  location: "BH, MG",
  description: "Competição de pesca esportiva no Pesqueiro Lago Verde com premiação para os maiores peixes e café da manhã incluso.",
  rules: "Uso obrigatório de anzol sem farpa. Permitido apenas pesca e soltura. Inscrição antecipada obrigatória.",
  currentAttendees: 80,
  totalCapacity: 100,
  image: evento1,
},
{
  id: 2,
  title: "Festival do Tucunaré BH",
  date: "April 20, 2025",
  time: "8:00 AM - 6:00 PM",
  location: "BH, MG",
  description: "Evento com torneios, oficinas de arremesso, food trucks e música ao vivo. Ideal para toda a família.",
  rules: "Permitido uso de iscas artificiais. Crianças devem estar acompanhadas de responsáveis.",
  currentAttendees: 250,
  totalCapacity: 400,
  image: evento2,
},
{
  id: 3,
  title: "Encontro de Pescadores Amadores de BH",
  date: "May 10, 2025",
  time: "9:00 AM - 4:00 PM",
  location: "BH, MG",
  description: "Reunião entre pescadores para troca de experiências, exposição de equipamentos e demonstrações de técnicas de pesca.",
  rules: "Proibido consumo de bebidas alcoólicas no local do evento. Traga seu próprio equipamento.",
  currentAttendees: 120,
  totalCapacity: 200,
  image: evento3,
},
{
  id: 4,
  title: "Noite do Peixe e Chopp Artesanal",
  date: "June 1, 2025",
  time: "6:00 PM - 11:00 PM",
  location: "BH, MG",
  description: "Evento gastronômico com pratos à base de peixes locais, música ao vivo e chopp artesanal. Ambiente familiar e descontraído.",
  rules: "Evento para maiores de 18 anos. Proibida entrada com bebidas externas.",
  currentAttendees: 60,
  totalCapacity: 150,
  image: evento4,
}];

interface EventsCarouselProps {
  onRegister: (eventId: number) => void;
}

export const EventsCarousel = ({ onRegister }: EventsCarouselProps) => {
  const [emblaRef, emblaApi] = useEmblaCarousel(
    { loop: true, align: "start" },
    [Autoplay({ delay: 5000, stopOnInteraction: false })]
  );

  const [selectedIndex, setSelectedIndex] = useState(0);
  const [scrollSnaps, setScrollSnaps] = useState<number[]>([]);

  const scrollPrev = useCallback(() => {
    if (emblaApi) emblaApi.scrollPrev();
  }, [emblaApi]);

  const scrollNext = useCallback(() => {
    if (emblaApi) emblaApi.scrollNext();
  }, [emblaApi]);

  const scrollTo = useCallback(
    (index: number) => {
      if (emblaApi) emblaApi.scrollTo(index);
    },
    [emblaApi]
  );

  const onSelect = useCallback(() => {
    if (!emblaApi) return;
    setSelectedIndex(emblaApi.selectedScrollSnap());
  }, [emblaApi]);

  useEffect(() => {
    if (!emblaApi) return;
    onSelect();
    setScrollSnaps(emblaApi.scrollSnapList());
    emblaApi.on("select", onSelect);
    emblaApi.on("reInit", onSelect);

    return () => {
      emblaApi.off("select", onSelect);
      emblaApi.off("reInit", onSelect);
    };
  }, [emblaApi, onSelect]);

  return (
    <div className="relative w-full">
      <div className="overflow-hidden" ref={emblaRef}>
        <div className="flex">
          {events.map((event) => (
            <div key={event.id} className="flex-[0_0_100%] min-w-0 md:flex-[0_0_50%] lg:flex-[0_0_33.333%] px-4">
              <EventCard {...event} onRegister={() => onRegister(event.id)} />
            </div>
          ))}
        </div>
      </div>

      {/* Navigation Buttons */}
      <Button
        variant="secondary"
        size="icon"
        className="absolute left-4 top-1/2 -translate-y-1/2 z-10 shadow-elegant hover:scale-110 transition-transform"
        onClick={scrollPrev}
      >
        <ChevronLeft className="h-5 w-5" />
      </Button>
      <Button
        variant="secondary"
        size="icon"
        className="absolute right-4 top-1/2 -translate-y-1/2 z-10 shadow-elegant hover:scale-110 transition-transform"
        onClick={scrollNext}
      >
        <ChevronRight className="h-5 w-5" />
      </Button>

      {/* Dot Indicators */}
      <div className="flex justify-center gap-2 mt-6">
        {scrollSnaps.map((_, index) => (
          <button
            key={index}
            className={cn(
              "w-2 h-2 rounded-full transition-all duration-300",
              index === selectedIndex
                ? "bg-primary w-8"
                : "bg-muted-foreground/30 hover:bg-muted-foreground/50"
            )}
            onClick={() => scrollTo(index)}
          />
        ))}
      </div>
    </div>
  );
};