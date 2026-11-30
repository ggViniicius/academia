
import { Component, ChangeDetectorRef } from '@angular/core';

interface Usuario {
  id: number;
  nome: string;
  status: string;
  _links: {
    [rel: string]: {
      href: string;
    };
  };
}

interface LinkHateoas {
  rel: string;
  href: string;
}

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {

  private readonly BASE_URL = 'http://localhost:8080';

  usuario: Usuario | null = null;
  links: LinkHateoas[] = [];
  erro = '';

  constructor(private cdr: ChangeDetectorRef) {}

  async buscarUsuario(id: string): Promise<void> {

    if (!id) {
      alert('Digite um ID de usuário');
      return;
    }

    this.erro = '';
    this.usuario = null;
    this.links = [];

    try {

      const response = await fetch(
        `${this.BASE_URL}/usuarios/${id}`
      );

      if (!response.ok) {
        throw new Error('Erro ao buscar usuário');
      }

      const data: Usuario = await response.json();

      this.usuario = data;

      this.links = Object.entries(data._links ?? {}).map(
        ([rel, link]) => ({
          rel,
          href: link.href
        })
      );

      // Solicita ao Angular a atualização da tela.
      this.cdr.markForCheck();

    } catch (error) {

      console.error(error);

      this.erro = error instanceof Error
        ? error.message
        : 'Erro inesperado';

      this.cdr.markForCheck();

    }
  }

  acessarLink(url: string): void {
    window.open(url, '_blank', 'noopener,noreferrer');
  }
}
