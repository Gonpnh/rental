"""Tests boite noire du graphe Compose (Java -> Python), bibliotheque standard uniquement.

Les conteneurs doivent deja tourner : `python scripts/course.py integration`.
"""

from __future__ import annotations

import json
import os
import unittest
from urllib.error import HTTPError
from urllib.request import urlopen

CAR_SERVICE_URL = os.environ.get("CAR_SERVICE_URL", "http://localhost:8080")


def get(path: str) -> tuple[int, bytes]:
    """Retourne (code HTTP, corps), y compris pour les reponses 4xx/5xx."""
    try:
        with urlopen(CAR_SERVICE_URL + path, timeout=10) as response:
            return response.status, response.read()
    except HTTPError as error:
        return error.code, error.read()


class InterServiceTest(unittest.TestCase):
    def test_known_car_returns_quote_from_pricing_service(self) -> None:
        status, body = get("/cars/ABC123/quote?days=3")

        self.assertEqual(status, 200, body)
        quote = json.loads(body)
        self.assertEqual(quote["category"], "economy")
        self.assertEqual(quote["days"], 3)
        # champ piege du contrat : un mauvais mapping donne null sans aucune erreur
        self.assertEqual(quote["daily_rate"], 40.0)
        self.assertEqual(quote["total"], 120.0)
        self.assertEqual(quote["currency"], "EUR")

    def test_unknown_car_returns_404(self) -> None:
        status, _ = get("/cars/ZZZ999/quote?days=3")

        self.assertEqual(status, 404)

    def test_zero_days_returns_400(self) -> None:
        status, _ = get("/cars/ABC123/quote?days=0")

        self.assertEqual(status, 400)


if __name__ == "__main__":
    unittest.main()
